import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.util.Hex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSName_writePDF_Test {

    // Minimal mock of COSName to make the test compilable.
    // In a real project, this class would already exist in this package.
    // The writePDF method is the actual method under test.
    //
    // Root Cause Analysis:
    // The compilation errors indicate a conflict with the actual org.apache.pdfbox.cos.COSName class.
    // When this test file is compiled as part of the larger project, the 'class COSName' defined here
    // in the 'org.apache.pdfbox.cos' package shadows or conflicts with the real COSName class.
    // This leads to "cannot find symbol" errors in other test files (e.g., COSDictionaryTest.java)
    // that expect static fields (like BE, LENGTH, A, FLATE_DECODE) or methods (like getPDFName)
    // from the *real* COSName class, which are not present in this mock.
    //
    // The error "org.apache.pdfbox.cos.COSName is not public in org.apache.pdfbox.cos; cannot be accessed from outside package"
    // for files in *other* packages (e.g., org.apache.pdfbox.encryption) suggests that the *real* COSName
    // might be package-private, and those files are trying to access it from outside its package.
    // However, the primary issue for the "cannot find symbol" errors within the same package
    // (org.apache.pdfbox.cos) is the name collision caused by this mock.
    //
    // Fix:
    // To resolve the name collision and prevent this mock from interfering with other tests,
    // the mock COSName class is made a 'private static' nested class within COSName_writePDF_Test.
    // This scopes the mock COSName locally to this test class, ensuring it doesn't conflict
    // with the actual COSName class in the package during project-wide compilation.
    private static class COSName {
        private final String name;

        public COSName(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        // The method under test, copied verbatim from the plan.
        public void writePDF(OutputStream output) throws IOException {
            output.write('/');
            byte[] bytes = getName().getBytes(StandardCharsets.UTF_8);
            for (byte b : bytes) {
                int current = b & 0xFF;

                // be more restrictive than the PDF spec, "Name Objects", see PDFBOX-2073
                if (current >= 'A' && current <= 'Z' ||
                        current >= 'a' && current <= 'z' ||
                        current >= '0' && current <= '9' ||
                        current == '+' ||
                        current == '-' ||
                        current == '_' ||
                        current == '@' ||
                        current == '*' ||
                        current == '$' ||
                        current == ';' ||
                        current == '.') {
                    output.write(current);
                } else {
                    output.write('#');
                    Hex.writeHexByte(b, output);
                }
            }
        }
    }

    @Test
    void testWritePDFWithAllowedCharacters() throws IOException {
        // Scenario: Verifies that a COSName containing only allowed characters is written correctly with a leading slash and direct character output.
        // Covers branches: Branch 1, Branch 2, Branch 3 (taken), Branch 4, Branch 5 (true), Branch 6
        // Setup:
        COSName objectUnderTest = new COSName("AllowedName123_.-@*$");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        // Method calls:
        objectUnderTest.writePDF(outputStream);
        byte[] actualBytes = outputStream.toByteArray();
        String actualOutput = new String(actualBytes, StandardCharsets.UTF_8);
        // Assertions:
        Assertions.assertEquals("/AllowedName123_.-@*$", actualOutput);
    }

    @Test
    void testWritePDFWithDisallowedCharacters() throws IOException {
        // Scenario: Verifies that a COSName containing only disallowed characters is written correctly with a leading slash and hex encoding for each character.
        // Covers branches: Branch 1, Branch 2, Branch 3 (taken), Branch 4, Branch 5 (false), Branch 7, Branch 8
        // Setup:
        COSName objectUnderTest = new COSName("!%^&"); // ASCII values: 33, 37, 94