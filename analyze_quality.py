import json, re

with open('c:/Users/Harini/Documents/thesis_research/PDFBOX-v5/results/results.json') as f:
    data = json.load(f)

def normalize(path):
    return path.replace('\\\\', '/').replace('\\', '/')

def count_assertions(path):
    try:
        with open(normalize(path), encoding='utf-8') as f:
            content = f.read()
        return len(re.findall(r'assert(?:Equals|True|False|NotNull|Null|That|Throws|DoesNotThrow|Same|NotSame|ArrayEquals)', content))
    except:
        return 0

def count_test_methods(path):
    try:
        with open(normalize(path), encoding='utf-8') as f:
            content = f.read()
        return len(re.findall(r'@Test', content))
    except:
        return 0

passed = [(k, v) for k, v in data.items() if v.get('status') == 'PASSED']
total_assertions = 0
total_tests = 0
single_test_files = 0
trivial = 0

for k, v in passed:
    path = v.get('test_file', '')
    if path:
        a = count_assertions(path)
        t = count_test_methods(path)
        total_assertions += a
        total_tests += t
        if t == 1:
            single_test_files += 1
        if a <= 1:
            trivial += 1

n = len(passed)
print(f'Passed tests: {n}')
print(f'Test files with only 1 test method: {single_test_files}/{n} ({100*single_test_files/n:.1f}%)')
print(f'Test files with <=1 assertion: {trivial}/{n} ({100*trivial/n:.1f}%)')
print(f'Average assertions per test file: {total_assertions/n:.2f}')
print(f'Average test methods per file: {total_tests/n:.2f}')
