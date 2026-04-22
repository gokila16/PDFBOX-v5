import os
import shutil

src_root = r'C:\Users\Harini\Documents\thesis_research\PDFBOX-v5\pdfbox\generated_tests'
dst_root = r'C:\Users\Harini\Documents\thesis_research\PDFBOX-v5\pdfbox\src\test\java'

copied = 0
skipped = 0
errors = 0

for dirpath, dirnames, filenames in os.walk(src_root):
    for filename in filenames:
        if not filename.endswith('_Test.java'):
            continue
        
        src_file = os.path.join(dirpath, filename)
        
        # Build the equivalent dst path
        rel_path = os.path.relpath(src_file, src_root)
        dst_file = os.path.join(dst_root, rel_path)
        
        # Create destination directory if needed
        os.makedirs(os.path.dirname(dst_file), exist_ok=True)
        
        # Only copy if not already there
        if not os.path.exists(dst_file):
            try:
                shutil.copy2(src_file, dst_file)
                copied += 1
            except Exception as e:
                print(f"ERROR copying {filename}: {e}")
                errors += 1
        else:
            skipped += 1

print(f"Copied:  {copied}")
print(f"Skipped (already exist): {skipped}")
print(f"Errors:  {errors}")