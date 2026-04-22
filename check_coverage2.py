import re, json
from pathlib import Path
from collections import defaultdict

BASE = "c:/Users/Harini/Documents/thesis_research/PDFBOX-v5"
PDFBOX_SRC = BASE + "/pdfbox/src/main/java/org/apache/pdfbox"

JAVA_KEYWORDS = {
    'if','while','for','switch','catch','return','new','throw','try','else','do',
    'assert','synchronized','import','package','class','interface','enum','extends',
    'implements','super','this','instanceof','case','default','break','continue',
    'finally','throws','void','static'
}
MODIFIERS = {'public','protected','private','static','final','synchronized',
             'abstract','native','default','strictfp','transient','volatile'}

def remove_comments(content):
    content = re.sub(r'/\*.*?\*/', '', content, flags=re.DOTALL)
    content = re.sub(r'//[^\n]*', '', content)
    return content

def get_class_name(content):
    m = re.search(r'\b(?:class|interface|enum)\s+(\w+)', content)
    return m.group(1) if m else None

def get_paren_end(text, start):
    depth, i = 0, start
    while i < len(text):
        if text[i] == '(':
            depth += 1
        elif text[i] == ')':
            depth -= 1
            if depth == 0:
                return i
        i += 1
    return i

def extract_public_methods(content, class_name, filepath):
    results = []
    clean = remove_comments(content)
    decl_re = re.compile(
        r'(?:(?:public|protected|private|static|final|synchronized|abstract|native|default)\s+)*'
        r'public\s+'
        r'(?:(?:static|final|synchronized|abstract|native|default)\s+)*'
        r'(?:<[^>]+>\s+)?'
        r'([\w\[\]<>,.? ]+?)\s+'
        r'(\w+)\s*\(',
        re.MULTILINE
    )
    for m in decl_re.finditer(clean):
        method_name = m.group(2)
        return_type = m.group(1).strip()
        if method_name in JAVA_KEYWORDS or return_type in JAVA_KEYWORDS or return_type in MODIFIERS:
            continue
        try:
            paren_pos = clean.index('(', m.end() - 1)
            end = get_paren_end(clean, paren_pos)
            sig_raw = clean[m.start():end+1].strip()
            rest = clean[end+1:end+120]
            tm = re.match(r'\s*throws\s+([\w\s,]+)', rest)
            if tm:
                sig_raw += ' throws ' + tm.group(1).strip()
            sig = re.sub(r'\s+', ' ', sig_raw)
            results.append({
                'class_name': class_name,
                'method_name': method_name,
                'signature': sig,
                'file': filepath
            })
        except Exception:
            continue
    return results

def normalize(s):
    return re.sub(r'\s+', ' ', s).strip()

# ── Scan all source files ────────────────────────────────────────────────────
java_files = list(Path(PDFBOX_SRC).rglob("*.java"))
source_methods = []
for jf in java_files:
    try:
        with open(str(jf), encoding='utf-8', errors='replace') as f:
            content = f.read()
        cls = get_class_name(content)
        if cls:
            source_methods.extend(extract_public_methods(content, cls, str(jf)))
    except Exception:
        pass

print("Source public methods: " + str(len(source_methods)))

# ── Load JSON ────────────────────────────────────────────────────────────────
with open(BASE + '/extracted_metadata_final.json', encoding='utf-8') as f:
    data = json.load(f)

def in_pdfbox_module(fp):
    fp = fp.replace('\\', '/')
    return '/pdfbox/' in fp and '/org/apache/pdfbox' in fp

json_entries = [e for e in data if in_pdfbox_module(e.get('file_path', ''))]
print("JSON entries (pdfbox module): " + str(len(json_entries)))

# Build lookup sets at different granularities
json_sigs_norm = set(normalize(e['signature']) for e in json_entries)

# (class_name, method_name) — ignores overloads
json_class_method = set((e['class_name'], e['method_name']) for e in json_entries)

# Coarse: just method_name per class, with param count
def param_count(sig):
    m = re.search(r'\(([^)]*)\)', sig)
    if not m or not m.group(1).strip():
        return 0
    return m.group(1).count(',') + 1

# Build: (class, method, param_count) from JSON
json_triples = set()
for e in json_entries:
    key = (e['class_name'], e['method_name'], param_count(e['signature']))
    json_triples.add(key)

# ── Categorise each source method ────────────────────────────────────────────
exact_match    = []
name_match     = []   # class+method match but not exact sig (overload/fmt diff)
truly_missing  = []

for m in source_methods:
    ns = normalize(m['signature'])
    key_cm = (m['class_name'], m['method_name'])
    if ns in json_sigs_norm:
        exact_match.append(m)
    elif key_cm in json_class_method:
        name_match.append(m)
    else:
        truly_missing.append(m)

print("\n=== COVERAGE SUMMARY ===")
print("Exact signature match:           " + str(len(exact_match)))
print("Class+method match (fmt diff):   " + str(len(name_match)))
print("Truly missing (not in JSON):     " + str(len(truly_missing)))
print("Total source public methods:     " + str(len(source_methods)))
covered = len(exact_match) + len(name_match)
pct = round(100.0 * covered / len(source_methods), 1) if source_methods else 0
print("Coverage (exact + name match):   " + str(covered) + " / " + str(len(source_methods)) + " = " + str(pct) + "%")

# ── Show truly missing grouped by class ──────────────────────────────────────
by_class = defaultdict(list)
for m in truly_missing:
    by_class[m['class_name']].append(m)

print("\n=== TRULY MISSING METHODS (" + str(len(truly_missing)) + " methods, " + str(len(by_class)) + " classes) ===")
for cls in sorted(by_class.keys()):
    entries = by_class[cls]
    rel = entries[0]['file'].replace('\\', '/').split('/org/apache/pdfbox/')[-1].rsplit('/', 1)[0]
    print("  " + cls + " [" + rel + "]: " + str(len(entries)))
    for m in entries:
        print("    - " + m['signature'][:105])

# ── Save reports ─────────────────────────────────────────────────────────────
out_missing = []
for m in truly_missing:
    out_missing.append({
        'class_name': m['class_name'],
        'method_name': m['method_name'],
        'signature': m['signature'],
        'file': m['file'].replace('\\', '/').split('/org/apache/pdfbox/')[-1]
    })

with open(BASE + '/missing_methods_report.json', 'w', encoding='utf-8') as f:
    json.dump(out_missing, f, indent=2, ensure_ascii=False)
print("\nFull missing list saved to missing_methods_report.json (" + str(len(out_missing)) + " entries)")
