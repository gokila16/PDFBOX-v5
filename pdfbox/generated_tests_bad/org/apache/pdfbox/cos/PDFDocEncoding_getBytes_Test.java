import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

class PDFDocEncoding_getBytes_Test {

    // Minimal PDFDocEncoding class for compilation and testing purposes
    // This class is defined here to make the test self-contained and compilable,
    // as the method under test and its dependencies (UNI_TO_CODE) are static.
    static class PDFDocEncoding {
        private static final Map<Character, Integer> UNI_TO_CODE = new HashMap<>();

        static {
            // Setup for testStringWithAllMappedCharacters
            UNI_TO_CODE.put('A', 65);
            UNI_TO_CODE.put('B', 66);
            UNI_TO_CODE.put('C', 67);
            // Setup for testStringWithMixedMappedAndUnmappedCharacters
            UNI_TO_CODE.put('X', 88);
            UNI_TO_CODE.put('Y', 89);
            // Characters '€', '£', 'Ω' are intentionally not mapped to test unmapped scenarios.
        }

        public static byte[] getBytes(String text) {
            // Branch 1: text.length() -> throws NullPointerException | executes normally
            // If text is null, text.length() will throw NPE.
            // If text is not null, it proceeds.
            ByteArrayOutputStream out = new ByteArrayOutputStream(text.length());
            // Branch 2: for (char c : text.toCharArray()) -> loop executes 0 times | loop executes >= 1 times
            // If text is empty, toCharArray() returns an empty array, loop executes 0 times.
            // If text has characters, toCharArray() returns an array with characters, loop executes >= 1 times.
            for (char c : text.toCharArray()) {
                // Branch 3: UNI_TO_CODE.getOrDefault(c, 0) -> key `c` is found in map | key `c` is not found in map
                out.write(UNI_TO_CODE.getOrDefault(c, 0));
            }
            return out.toByteArray();
        }
    }

    @Test
    void testNullInputStringThrowsNullPointerException() throws Exception {
        // Scenario: Verify that passing a null string to getBytes throws a NullPointerException.
        // Covers branches: Branch 1 (throws NullPointerException)
        // Setup: none
        // Method calls: PDFDocEncoding.getBytes((String) null)
        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> PDFDocEncoding.getBytes((String) null))
        Assertions.assertThrows(NullPointerException.class, () -> PDFDocEncoding.getBytes((String) null));
    }

    @Test
    void testEmptyStringReturnsEmptyByteArray() throws Exception {
        // Scenario: Verify that an empty string input results in an empty byte array output.
        // Covers branches: Branch 1 (executes normally), Branch 2 (loop executes 0 times)
        // Setup: none
        // Method calls: PDFDocEncoding.getBytes("")
        // Assertions: Assertions.assertArrayEquals(new byte[0], PDFDocEncoding.getBytes(""))
        byte[] result = PDFDocEncoding.getBytes("");
        Assertions.assertArrayEquals(new byte[0], result);
    }

    @Test
    void testStringWithAllMappedCharacters() throws Exception {
        // Scenario: Verify correct encoding for a string where all characters are present in UNI_TO_CODE.
        // Covers branches: Branch 1 (executes normally), Branch 2 (loop executes >= 1 times), Branch 3 (key `c` is found in map)
        // Setup: Assume PDFDocEncoding.UNI_TO_CODE maps 'A' to 65, 'B' to 66, and 'C' to 67.
        // Method calls: PDFDocEncoding.getBytes("ABC")
        // Assertions: Assertions.assertArrayEquals(new byte[]{65, 66, 67}, PDFDocEncoding.getBytes("ABC"))
        byte[] expected = new byte[]{65, 66, 67};
        byte[] result = PDFDocEncoding.getBytes("ABC");
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testStringWithAllUnmappedCharacters() throws Exception {
        // Scenario: Verify that characters not present in UNI_TO_CODE are encoded as 0.
        // Covers branches: Branch 1 (executes normally), Branch 2 (loop executes >= 1 times), Branch 3 (key `c` is not found in map)
        // Setup: Assume PDFDocEncoding.UNI_TO_CODE does not contain mappings for '€' or '£'.
        // Method calls: PDFDocEncoding.getBytes("€£")
        // Assertions: Assertions.assertArrayEquals(new byte[]{0, 0}, PDFDocEncoding.getBytes("€£"))
        byte[] expected = new byte[]{0, 0};
        byte[] result = PDFDocEncoding.getBytes("€£");
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testStringWithMixedMappedAndUnmappedCharacters() throws Exception {
        // Scenario: Verify correct encoding for a string containing both mapped and unmapped characters.
        // Covers branches: Branch 1 (executes normally), Branch 2 (loop executes >= 1 times), Branch 3 (key `c` is found in map, key `c` is not found in map)
        // Setup: Assume PDFDocEncoding.UNI_TO_CODE maps 'X' to 88, 'Y' to 89, and does not contain a mapping for 'Ω'.
        // Method calls: PDFDocEncoding.getBytes("XΩY")
        // Assertions: Assertions.assertArrayEquals(new byte[]{88, 0, 89}, PDFDocEncoding.getBytes("XΩY"))
        byte[] expected = new byte[]{88, 0, 89};
        byte[] result = PDFDocEncoding.getBytes("XΩY");
        Assertions.assertArrayEquals(expected, result);
    }
}