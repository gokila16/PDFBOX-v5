import json, re
from collections import Counter

with open('c:/Users/Harini/Documents/thesis_research/PDFBOX-v5/results/results.json') as f:
    data = json.load(f)

compile_failed = [(k, v) for k, v in data.items() if v.get('status') == 'COMPILE_FAILED')]

incompat = [(k, v) for k, v in compile_failed if 'incompatible types' in v.get('error_message', '')]

print(f"Total incompatible types errors: {len(incompat)}")

patterns = Counter()
examples = {}

for k, v in incompat:
    err = v.get('error_message', '')
    # Extract the "required: X, found: Y" pattern
    matches = re.findall(r'required:\s*(.+?)\n.*?found:\s*(.+?)\n', err)
    for req, found in matches:
        key = f"required: {req.strip()} | found: {found.strip()}"
        patterns[key] += 1
        if key not in examples:
            examples[key] = k

    # Also catch lambda-specific pattern
    if 'incompatible parameter types in lambda' in err:
        patterns['lambda parameter type mismatch'] += 1
        if 'lambda parameter type mismatch' not in examples:
            examples['lambda parameter type mismatch'] = k

print("\nTop incompatible type patterns (required vs found):")
for pat, count in patterns.most_common(20):
    print(f"  [{count}] {pat}")
    print(f"        example: {examples.get(pat, '')}")

# Show full error for top 3 unique patterns
print("\n--- Full error samples ---")
shown = set()
for k, v in incompat:
    err = v.get('error_message', '')
    lines = [l.strip() for l in err.split('\n') if 'incompatible' in l or 'required' in l or 'found' in l]
    sig = tuple(lines[:3])
    if sig not in shown and len(shown) < 8:
        shown.add(sig)
        print(f"\n{k}:")
        for l in lines[:4]:
            print(f"  {l}")
