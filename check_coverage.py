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

def extract_public_methods(content, class_name):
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
            results.append({'class_name': class_name, 'method_name': method_name, 'signature': sig})
        except Exception:
            continue
    return results

# ── Scan source ──────────────────────────────────────────────────────────────
java_files = list(Path(PDFBOX_SRC).rglob("*.java"))
print("Java files in pdfbox/org/apache/pdfbox: " + str(len(java_files)))

source_methods = []
for jf in java_files:
    try:
        with open(str(jf), encoding='utf-8', errors='replace') as f:
            content = f.read()
        cls = get_class_name(content)
        if not cls:
            continue
        methods = extract_public_methods(content, cls)
        for m in methods:
            m['file'] = str(jf)
            source_methods.append(m)
    except Exception:
        pass

print("Total public methods found in source: " + str(len(source_methods)))

# ── Load JSON ────────────────────────────────────────────────────────────────
with open(BASE + '/extracted_metadata_final.json', encoding='utf-8') as f:
    data = json.load(f)

# Keep only entries whose file_path is inside the pdfbox module
def in_pdfbox_module(fp):
    fp = fp.replace('\\', '/')
    return '/pdfbox/' in fp and '/org/apache/pdfbox' in fp

json_entries = [e for e in data if in_pdfbox_module(e.get('file_path', ''))]
print("JSON entries from pdfbox module: " + str(len(json_entries)))

def normalize_sig(sig):
    return re.sub(r'\s+', ' ', sig).strip()

json_sigs = set(normalize_sig(e['signature']) for e in json_entries)
# Also build (class, method_name) set for a coarser check
json_class_method = set((e['class_name'], e['method_name']) for e in json_entries)

# ── Find missing ──────────────────────────────────────────────────────────────
missing_sig   = []   # signature not matched exactly
present_count = 0

for m in source_methods:
    ns = normalize_sig(m['signature'])
    if ns in json_sigs:
        present_count += 1
    else:
        missing_sig.append(m)

print("\n=== COVERAGE SUMMARY ===")
print("Present in JSON (exact sig match): " + str(present_count))
print("Missing from JSON:                 " + str(len(missing_sig)))
print("Total source public methods:       " + str(len(source_methods)))
coverage = 100.0 * present_count / len(source_methods) if source_methods else 0
print("Coverage:                          " + str(round(coverage, 1)) + "%")

# ── Group missing by class ────────────────────────────────────────────────────
by_class = defaultdict(list)
for m in missing_sig:
    by_class[m['class_name']].append(m)

print("\n=== MISSING BY CLASS (" + str(len(by_class)) + " classes) ===")
for cls in sorted(by_class.keys()):
    entries = by_class[cls]
    rel_file = entries[0]['file'].replace('\\', '/').split('/org/apache/pdfbox/')[-1].rsplit('/', 1)[0]
    print("  " + cls + " [" + rel_file + "]: " + str(len(entries)) + " missing")
    for m in entries:
        print("    - " + m['signature'][:110])

# ── Save full missing list ────────────────────────────────────────────────────
out = []
for m in missing_sig:
    out.append({
        'class_name': m['class_name'],
        'method_name': m['method_name'],
        'signature': m['signature'],
        'file': m['file'].replace('\\', '/').split('/org/apache/pdfbox/')[-1]
    })

with open(BASE + '/missing_methods_report.json', 'w', encoding='utf-8') as f:
    json.dump(out, f, indent=2, ensure_ascii=False)
print("\nFull missing list saved to missing_methods_report.json")
