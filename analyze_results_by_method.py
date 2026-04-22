"""
Parse surefire XML reports for generated tests and group pass/fail by method under test.

Generated test class names follow: {ClassName}_{methodName}_{overloadN}_Test
  e.g. Loader_loadPDF_0_Test, PDFStreamEngine_processOperator_Test

Method group is derived as ClassName.methodName (overload number stripped).
Class names are PascalCase; method names are camelCase — the first
underscore-separated segment starting with a lowercase letter marks the
start of the method name.
"""

import os
import re
import xml.etree.ElementTree as ET
from collections import defaultdict

REPORT_DIR = "pdfbox/target/surefire-reports"


def extract_method_group(simple_classname):
    """
    Given a simple class name like 'Loader_loadPDF_0_Test', return
    'Loader.loadPDF [0]' as the method group key.

    Each overload is kept as a separate entry so that a failing overload N
    does not drag down passing overload M of the same method.
    """
    # Strip _Test suffix
    name = re.sub(r'_Test$', '', simple_classname)
    parts = name.split('_')

    # Detect trailing overload number
    overload_suffix = ''
    if parts and parts[-1].isdigit():
        overload_suffix = f' [{parts[-1]}]'
        parts = parts[:-1]

    if not parts:
        return simple_classname, '?'

    # Find the split point: first segment that starts with a lowercase letter
    # = start of the method name
    method_start = None
    for i, p in enumerate(parts):
        if p and p[0].islower():
            method_start = i
            break

    if method_start is None:
        method_start = len(parts) - 1

    class_name  = '_'.join(parts[:method_start])
    method_name = '_'.join(parts[method_start:]) + overload_suffix
    return class_name or simple_classname, method_name or '?'


def is_generated_test(fq_classname):
    """Generated test class names end with _Test (with an underscore before Test)."""
    simple = fq_classname.split('.')[-1]
    return simple.endswith('_Test')


def parse_reports(report_dir):
    """Returns dict: method_group -> {'pass': N, 'fail': N, 'error': N}"""
    groups = defaultdict(lambda: {'pass': 0, 'fail': 0, 'error': 0})

    for fname in os.listdir(report_dir):
        if not fname.startswith('TEST-') or not fname.endswith('.xml'):
            continue

        fq_classname = fname[len('TEST-'):-len('.xml')]
        if not is_generated_test(fq_classname):
            continue

        simple = fq_classname.split('.')[-1]
        cls, method = extract_method_group(simple)
        group_key = f"{cls}.{method}"

        try:
            root = ET.parse(os.path.join(report_dir, fname)).getroot()
        except ET.ParseError:
            continue

        for tc in root.findall('testcase'):
            has_failure = tc.find('failure') is not None
            has_error   = tc.find('error')   is not None
            if has_failure:
                groups[group_key]['fail'] += 1
            elif has_error:
                groups[group_key]['error'] += 1
            else:
                groups[group_key]['pass'] += 1

    return groups


def main():
    groups = parse_reports(REPORT_DIR)

    if not groups:
        print(f"No generated test reports found in {REPORT_DIR}")
        return

    # Compute totals per group
    rows = []
    for group, counts in sorted(groups.items()):
        p  = counts['pass']
        f  = counts['fail']
        e  = counts['error']
        total = p + f + e
        pass_pct = 100 * p / total if total else 0
        fail_pct = 100 * (f + e) / total if total else 0
        rows.append((group, p, f, e, total, pass_pct, fail_pct))

    # Sort by fail% descending so worst methods appear first
    rows.sort(key=lambda r: -r[6])

    # Print table
    col_w = max(len(r[0]) for r in rows) + 2
    header = f"{'Method':<{col_w}} {'Pass':>5} {'Fail':>5} {'Err':>5} {'Total':>6}  {'Pass%':>6}  {'Fail%':>6}"
    print(header)
    print('-' * len(header))

    for group, p, f, e, total, pass_pct, fail_pct in rows:
        status = 'FAIL' if fail_pct > 0 else 'OK'
        print(f"{group:<{col_w}} {p:>5} {f:>5} {e:>5} {total:>6}  {pass_pct:>5.1f}%  {fail_pct:>5.1f}%  {status}")

    print('-' * len(header))
    total_p  = sum(r[1] for r in rows)
    total_f  = sum(r[2] for r in rows)
    total_e  = sum(r[3] for r in rows)
    total_all = sum(r[4] for r in rows)
    print(f"{'TOTAL':<{col_w}} {total_p:>5} {total_f:>5} {total_e:>5} {total_all:>6}  "
          f"{100*total_p/total_all:>5.1f}%  {100*(total_f+total_e)/total_all:>5.1f}%")

    print(f"\nMethods with 100% pass : {sum(1 for r in rows if r[6] == 0)}")
    print(f"Methods with any failure: {sum(1 for r in rows if r[6] > 0)}")
    print(f"Total methods covered  : {len(rows)}")


if __name__ == '__main__':
    main()
