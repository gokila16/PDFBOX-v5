import json, re, os

with open('c:/Users/Harini/Documents/thesis_research/PDFBOX-v5/results/results.json') as f:
    data = json.load(f)

def normalize_path(p):
    return p.replace('\\', '/')

def classify_test(path):
    try:
        with open(normalize_path(path), encoding='utf-8') as f:
            content = f.read()
        has_npe = bool(re.search(r'assertThrows\(NullPointerException', content))
        has_throwable = bool(re.search(r'assertThrows\(Throwable', content))
        has_does_not_throw = bool(re.search(r'assertDoesNotThrow', content))
        has_real = bool(re.search(r'assert(?:Equals|True|False|NotNull|Null|That|Same)', content))
        return has_npe, has_throwable, has_does_not_throw, has_real
    except:
        return False, False, False, False

passed = [(k, v) for k, v in data.items() if v.get('status') == 'PASSED']

npe_only = 0
throwable_only = 0
does_not_throw_only = 0
real_assertions = 0
mixed = 0

for k, v in passed:
    path = v.get('test_file', '')
    if path:
        has_npe, has_throwable, has_does_not_throw, has_real = classify_test(path)
        if has_real:
            real_assertions += 1
        elif has_does_not_throw:
            does_not_throw_only += 1
        elif has_npe:
            npe_only += 1
        elif has_throwable:
            throwable_only += 1
        else:
            mixed += 1

n = len(passed)
print(f'Total passed: {n}')
print(f'With real value assertions: {real_assertions} ({100*real_assertions/n:.1f}%)')
print(f'Only assertDoesNotThrow: {does_not_throw_only} ({100*does_not_throw_only/n:.1f}%)')
print(f'Only NPE assertions: {npe_only} ({100*npe_only/n:.1f}%)')
print(f'Only Throwable assertions: {throwable_only} ({100*throwable_only/n:.1f}%)')
print(f'Other/none: {mixed} ({100*mixed/n:.1f}%)')
