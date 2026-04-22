import json, re

with open('c:/Users/Harini/Documents/thesis_research/PDFBOX-v5/results/results.json') as f:
    data = json.load(f)

compile_failed = [(k, v) for k, v in data.items() if v.get('status') == 'COMPILE_FAILED']

# Find files where assertEquals(float,float) is the error
equals_files = []
for k, v in compile_failed:
    err = v.get('error_message', '')
    if 'assertEquals(float,float)' in err or 'assertEquals(double,double)' in err:
        equals_files.append((k, err))

print(f"Files with assertEquals(float,float) or (double,double) error: {len(equals_files)}")
print("\nSamples:")
for k, err in equals_files[:5]:
    print(f"\n  {k}")
    lines = [l for l in err.split('\n') if 'assertEquals' in l and 'ERROR' in l]
    for l in lines[:2]:
        print(f"    {l.strip()}")

# Also check: is assertEquals the ONLY error in those files?
only_equals = 0
mixed = 0
for k, err in equals_files:
    other_errors = [l for l in err.split('\n') if '[ERROR]' in l and 'assertEquals' not in l and 'COMPILATION ERROR' not in l and 'Failed to execute' not in l and 'Compilation failure' not in l and 'maven' not in l.lower() and 'Help' not in l and 'switch' not in l and '-e' not in l and '-X' not in l and 're-run' not in l.lower()]
    if not other_errors:
        only_equals += 1
    else:
        mixed += 1

print(f"\nFiles where assertEquals is the ONLY error: {only_equals}")
print(f"Files where there are OTHER errors too: {mixed}")
