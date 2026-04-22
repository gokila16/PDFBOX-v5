import re, json
from pathlib import Path

BASE = "c:/Users/Harini/Documents/thesis_research/PDFBOX-v5"
PDFBOX_SRC = BASE + "/pdfbox/src/main/java/org/apache/pdfbox"

with open(BASE + '/missing_methods_report.json', encoding='utf-8') as f:
    missing = json.load(f)

def remove_comments(content):
    content = re.sub(r'/\*.*?\*/', '', content, flags=re.DOTALL)
    content = re.sub(r'//[^\n]*', '', content)
    return content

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

def extract_body(content, method_name):
    clean = remove_comments(content)
    pattern = re.compile(r'\b' + re.escape(method_name) + r'\s*\(')
    for m in pattern.finditer(clean):
        paren_pos = clean.index('(', m.end() - 1)
        end = get_paren_end(clean, paren_pos)
        rest = clean[end+1:]
        brace_m = re.search(r'\{', rest)
        if not brace_m:
            continue
        brace_start = end + 1 + brace_m.start()
        depth, i = 0, brace_start
        while i < len(clean):
            if clean[i] == '{':
                depth += 1
            elif clean[i] == '}':
                depth -= 1
                if depth == 0:
                    return clean[brace_start:i+1].strip()
            i += 1
    return None

def is_getter_like(body):
    """More thorough check: is this really just a getter/simple accessor?"""
    if body is None:
        return True, 'abstract'
    inner = body.strip('{}').strip()
    lines = [l.strip() for l in inner.splitlines() if l.strip()]

    joined = ' '.join(lines)

    # Pure field return
    if re.match(r'^return\s+[\w.]+\s*;$', joined):
        return True, 'return field'
    # Null-check getter: if x == null { x = ...; } return x;
    if len(lines) <= 4 and re.search(r'return\s+\w+\s*;', joined) and re.search(r'==\s*null', joined):
        return True, 'lazy-init getter'
    # Cast getter: return (Type) something;
    if re.match(r'^return\s*\([A-Z]\w+\)\s*[\w.()]+\s*;$', joined):
        return True, 'cast getter'
    # COSBase/wrapper getter: return dict.getXxx / getCOSObject().getXxx
    if re.match(r'^return\s+\w+\.get\w+\([^)]*\)\s*;$', joined):
        return True, 'delegate getter'
    # Arithmetic getter (return a + b or array ops)
    if len(lines) <= 2:
        return True, 'short body'
    return False, 'non-trivial (' + str(len(lines)) + ' lines)'

# Load source files
file_cache = {}
for jf in Path(PDFBOX_SRC).rglob("*.java"):
    try:
        with open(str(jf), encoding='utf-8', errors='replace') as f:
            file_cache[jf.stem] = f.read()
    except Exception:
        pass

# Filter to the 101 "non-trivial" from previous run — re-classify them
JAVA_KEYWORDS = {
    'if','while','for','switch','catch','return','new','throw','try','else','do',
    'assert','synchronized','import','package','class','interface','enum','extends',
    'implements','super','this','instanceof','case','default','break','continue',
    'finally','throws','void','static'
}
MODIFIERS = {'public','protected','private','static','final','synchronized',
             'abstract','native','default','strictfp','transient','volatile'}

def classify_body(body):
    if body is None:
        return 'abstract/interface'
    inner = body.strip('{}').strip()
    if not inner:
        return 'empty'
    lines = [l.strip() for l in inner.splitlines() if l.strip()]
    if len(lines) <= 2:
        return 'short'
    return 'multi-line'

# Re-find the 101 non-trivial ones
nontrivial_in_prev = []
for m in missing:
    content = file_cache.get(m['class_name'])
    if content is None:
        continue
    body = extract_body(content, m['method_name'])
    cat = classify_body(body)
    if cat == 'multi-line':
        nontrivial_in_prev.append((m, body))

print("Re-examining " + str(len(nontrivial_in_prev)) + " previously 'non-trivial' methods:\n")

truly_complex = []
getter_like    = []

for m, body in nontrivial_in_prev:
    is_g, reason = is_getter_like(body)
    if is_g:
        getter_like.append((m, body, reason))
    else:
        truly_complex.append((m, body, reason))

print("Getter-like (despite multi-line): " + str(len(getter_like)))
print("Truly complex / worth including:  " + str(len(truly_complex)))

print("\n=== GETTER-LIKE BODIES (sample) ===")
for m, body, reason in getter_like[:5]:
    print("  [" + m['class_name'] + "] " + m['signature'][:80] + "  <- " + reason)
    print("  Body: " + body[:120].replace('\n', ' ') + "\n")

print("\n=== TRULY COMPLEX MISSING METHODS ===")
for m, body, reason in truly_complex:
    print("  [" + m['class_name'] + "] " + m['signature'][:90] + "  <- " + reason)
    print("  Body: " + body[:200].replace('\n', ' ').strip() + "\n")
