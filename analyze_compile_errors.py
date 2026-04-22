import json, re
from collections import Counter

with open('c:/Users/Harini/Documents/thesis_research/PDFBOX-v5/results/results.json') as f:
    data = json.load(f)

compile_failed = [(k, v) for k, v in data.items() if v.get('status') == 'COMPILE_FAILED']

junit_import_errors = []
other_symbol_errors = []
other_errors = []

for k, v in compile_failed:
    err = v.get('error_message', '')
    symbols = re.findall(r'cannot find symbol.*?symbol:\s*(.*?)\n', err)

    is_junit = any('junit' in s.lower() or 'Assertions' in s or 'Test' in s for s in symbols)
    is_symbol = 'cannot find symbol' in err

    if is_junit:
        junit_import_errors.append((k, err, symbols))
    elif is_symbol:
        other_symbol_errors.append((k, err, symbols))
    else:
        other_errors.append((k, err))

print(f"Total COMPILE_FAILED: {len(compile_failed)}")
print(f"  'cannot find symbol' - JUnit/Assertions related: {len(junit_import_errors)}")
print(f"  'cannot find symbol' - OTHER reasons: {len(other_symbol_errors)}")
print(f"  Other errors (not symbol): {len(other_errors)}")

print("\n--- Sample OTHER symbol errors (non-JUnit) ---")
for k, err, symbols in other_symbol_errors[:8]:
    print(f"\n{k}:")
    for s in symbols[:3]:
        print(f"  symbol: {s}")

print("\n--- Other error types (non-symbol) ---")
other_types = Counter()
for k, err, in other_errors:
    if 'incompatible types' in err:
        other_types['incompatible types'] += 1
    elif 'constructor' in err.lower():
        other_types['constructor mismatch'] += 1
    elif 'abstract' in err.lower():
        other_types['abstract class'] += 1
    elif 'unreported exception' in err.lower():
        other_types['unreported exception'] += 1
    elif 'already defined' in err.lower():
        other_types['duplicate definition'] += 1
    else:
        # extract first ERROR line
        first = re.search(r'\[ERROR\] .*?:(.*)', err)
        other_types[first.group(1).strip()[:60] if first else 'unknown'] += 1

for t, c in other_types.most_common(15):
    print(f"  {t}: {c}")
