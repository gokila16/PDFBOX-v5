import json
import shutil
from pathlib import Path

RESULTS_FILE = Path("results/results.json")
GENERATED_TESTS_DIR = Path("pdfbox/generated_tests")
FAILED_TESTS_DIR = Path("pdfbox/generated_tests_failed")

with open(RESULTS_FILE) as f:
    data = json.load(f)

moved = 0
skipped_no_file = 0
skipped_not_found = 0
already_passed = 0

for method, entry in data.items():
    status = entry["status"]

    if status == "PASSED":
        already_passed += 1
        continue

    test_file = entry.get("test_file")
    if not test_file:
        skipped_no_file += 1
        continue

    src = Path(test_file)
    if not src.exists():
        skipped_not_found += 1
        print(f"NOT FOUND: {src}")
        continue

    # Compute destination preserving package structure under generated_tests
    try:
        rel = src.relative_to(GENERATED_TESTS_DIR.resolve())
    except ValueError:
        # test_file path may not be relative to cwd; try resolving from project root
        rel = src.relative_to(GENERATED_TESTS_DIR.resolve())

    dest = FAILED_TESTS_DIR / rel
    dest.parent.mkdir(parents=True, exist_ok=True)
    shutil.move(str(src), str(dest))
    print(f"[{status}] Moved: {rel}")
    moved += 1

print(f"\nDone.")
print(f"  Moved to generated_tests_failed : {moved}")
print(f"  Left in generated_tests (PASSED): {already_passed}")
print(f"  Skipped (no test_file generated): {skipped_no_file}")
print(f"  Skipped (file not found on disk): {skipped_not_found}")
