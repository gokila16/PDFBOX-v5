import json, re
from collections import Counter

with open('c:/Users/Harini/Documents/thesis_research/PDFBOX-v5/results/results.json') as f:
    data = json.load(f)

compile_failed = [(k, v) for k, v in data.items() if v.get('status') == 'COMPILE_FAILED']

symbol_errors = [(k, v) for k, v in compile_failed if 'cannot find symbol' in v.get('error_message', '')]

# Extract what symbols are missing
missing_symbols = Counter()
missing_by_class = Counter()

for k, v in symbol_errors:
    err = v.get('error_message', '')
    # Extract symbol lines
    symbols = re.findall(r'symbol:\s+(?:method|class|variable|constructor)\s+(\S+)', err)
    locations = re.findall(r'location:\s+(?:class|interface)\s+(\S+)', err)
    for s in symbols:
        missing_symbols[s] += 1
    for loc in locations:
        missing_by_class[loc] += 1

print(f"Total 'cannot find symbol' errors: {len(symbol_errors)}")
print("\nTop missing symbols (method/class/variable names):")
for sym, count in missing_symbols.most_common(20):
    print(f"  {sym}: {count}")

print("\nTop classes where symbols are missing:")
for cls, count in missing_by_class.most_common(15):
    print(f"  {cls}: {count}")

# Also check if any are junit-related
junit_related = [(k, v) for k, v in symbol_errors if 'junit' in v.get('error_message','').lower() or 'Assertions' in v.get('error_message','')]
print(f"\nJUnit-related symbol errors: {len(junit_related)}")

# Sample a few non-junit symbol errors to see what's missing
print("\n--- Sample 'cannot find symbol' errors ---")
for k, v in symbol_errors[:5]:
    err = v.get('error_message', '')
    lines = [l for l in err.split('\n') if 'symbol' in l or 'location' in l]
    print(f"\n{k}:")
    for l in lines[:4]:
        print(f"  {l.strip()}")
