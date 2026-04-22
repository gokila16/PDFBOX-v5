import re, json
from pathlib import Path
from collections import Counter

BASE = "c:/Users/Harini/Documents/thesis_research/PDFBOX-v5"

with open(BASE + '/missing_methods_report.json', encoding='utf-8') as f:
    missing = json.load(f)

PDFBOX_SRC = BASE + "/pdfbox/src/main/java/org/apache/pdfbox"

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
    """Extract method body for a given method name."""
    clean = remove_comments(content)
    pattern = re.compile(r'\b' + re.escape(method_name) + r'\s*\(')
    for m in pattern.finditer(clean):
        paren_pos = clean.index('(', m.end() - 1)
        end = get_paren_end(clean, paren_pos)
        # find opening brace of body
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

def classify_body(body):
    if body is None:
        return 'abstract/interface'
    inner = body.strip('{}').strip()
    if not inner:
        return 'empty body'
    lines = [l.strip() for l in inner.splitlines() if l.strip()]
    if len(lines) <= 2:
        # single-line body
        line = ' '.join(lines)
        if re.match(r'^return\s+\w+(\.\w+)*\s*;$', line):
            return 'simple getter (return field)'
        if re.match(r'^this\.\w+\s*=\s*.+;$', line):
            return 'simple setter'
        if re.match(r'^return\s+(true|false|null|-?\d+)\s*;$', line):
            return 'constant return'
        if re.match(r'^return\s+', line):
            return 'simple return'
        if re.match(r'^super\.', line) or re.match(r'^return\s+super\.', line):
            return 'super delegation'
        return 'short body (<=2 lines): ' + line[:60]
    return 'non-trivial body (' + str(len(lines)) + ' lines)'

# Load source files into cache
print("Loading source files...")
file_cache = {}
java_files = list(Path(PDFBOX_SRC).rglob("*.java"))
for jf in java_files:
    try:
        with open(str(jf), encoding='utf-8', errors='replace') as f:
            file_cache[jf.stem] = f.read()  # key by class name (filename stem)
    except Exception:
        pass

# Classify each missing method
print("Classifying " + str(len(missing)) + " missing methods...\n")

categories = Counter()
non_trivial = []

for m in missing:
    cls = m['class_name']
    method = m['method_name']
    content = file_cache.get(cls)
    if content is None:
        categories['source file not found'] += 1
        continue
    body = extract_body(content, method)
    cat = classify_body(body)
    # Simplify category label
    if cat.startswith('non-trivial'):
        categories['non-trivial body'] += 1
        non_trivial.append(m)
    elif cat.startswith('short body'):
        categories['short body (<=2 lines)'] += 1
    else:
        categories[cat] += 1

print("=== BODY CLASSIFICATION OF MISSING METHODS ===")
for cat, count in sorted(categories.items(), key=lambda x: -x[1]):
    pct = round(100.0 * count / len(missing), 1)
    print("  " + str(count).rjust(5) + "  (" + str(pct) + "%)  " + cat)

print("\n=== NON-TRIVIAL MISSING METHODS (" + str(len(non_trivial)) + ") ===")
for m in non_trivial[:30]:
    print("  [" + m['class_name'] + "] " + m['signature'][:100])
