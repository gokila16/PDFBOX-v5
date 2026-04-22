package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;

public class GlyphList_sequenceToName_Test {

    // Mock implementation of the class containing the method for testing
    private static class GlyphList {
        private final Map<String, String> unicodeToName;

        public GlyphList() {
            unicodeToName = new HashMap<>();
            // Sample data for testing
            unicodeToName.put("0041", "A"); // Unicode for 'A'
            unicodeToName.put("0042", "B"); // Unicode for 'B'
            unicodeToName.put("0043", "C"); // Unicode for 'C'
        }

        public String sequenceToName(String unicodeSequence) {
            String name = unicodeToName.get(unicodeSequence);
            if (name == null) {
                return ".notdef";
            }
            return name;
        }
    }

    @Test
    public void testSequenceToName_ValidUnicode_ReturnsCorrectName() {
        GlyphList glyphList = new GlyphList();

        // Test with a valid Unicode sequence for 'A'
        String unicodeSequenceA = "0041";
        String expectedNameA = "A";
        String actualNameA = glyphList.sequenceToName(unicodeSequenceA);
        assertEquals(expectedNameA, actualNameA, "The name for Unicode sequence '0041' should be 'A'.");

        // Test with a valid Unicode sequence for 'B'
        String unicodeSequenceB = "0042";
        String expectedNameB = "B";
        String actualNameB = glyphList.sequenceToName(unicodeSequenceB);
        assertEquals(expectedNameB, actualNameB, "The name for Unicode sequence '0042' should be 'B'.");

        // Test with a valid Unicode sequence for 'C'
        String unicodeSequenceC = "0043";
        String expectedNameC = "C";
        String actualNameC = glyphList.sequenceToName(unicodeSequenceC);
        assertEquals(expectedNameC, actualNameC, "The name for Unicode sequence '0043' should be 'C'.");
    }

    @Test
    public void testSequenceToName_InvalidUnicode_ReturnsNotDef() {
        GlyphList glyphList = new GlyphList();

        // Test with an invalid Unicode sequence
        String invalidUnicodeSequence = "9999"; // Not defined in the mock data
        String expectedName = ".notdef";
        String actualName = glyphList.sequenceToName(invalidUnicodeSequence);
        assertEquals(expectedName, actualName, "The name for an undefined Unicode sequence should be '.notdef'.");
    }
}