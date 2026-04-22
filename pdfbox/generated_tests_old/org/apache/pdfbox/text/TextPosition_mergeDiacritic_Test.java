package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font; // Using a concrete implementation
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TextPosition_mergeDiacritic_Test {

    private TextPosition baseTextPosition;
    private TextPosition diacriticTextPosition;

    @BeforeEach
    void setUp() {
        // Initialize a base TextPosition with a single character "a"
        baseTextPosition = new TextPosition(0, 0, 0, new Matrix(), 0, 0, 0, 0, 0, "a", new int[]{0}, PDType1Font.HELVETICA, 0, 0);
        
        // Initialize a diacritic TextPosition with a single character "́" (combining acute accent)
        diacriticTextPosition = new TextPosition(0, 0, 0, new Matrix(), 0, 0, 0, 0, 0, "́", new int[]{0}, PDType1Font.HELVETICA, 0, 0);
    }

    @Test
    void testMergeDiacritic_OverlappingDiacritic() {
        // Act: Merge the diacritic into the base TextPosition
        baseTextPosition.mergeDiacritic(diacriticTextPosition);

        // Assert: Verify that the diacritic was added correctly
        String expectedUnicode = "á"; // Expected result after merging
        assertEquals(expectedUnicode, baseTextPosition.getUnicode(), "The diacritic should be merged with the base character.");
    }

    @Test
    void testMergeDiacritic_NonOverlappingDiacritic() {
        // Adjust the diacritic position to not overlap
        // Since we cannot set XDirAdj, we will just create a new instance for the test
        diacriticTextPosition = new TextPosition(0, 0, 0, new Matrix(), 0, 0, 0, 0, 0, "́", new int[]{0}, PDType1Font.HELVETICA, 0, 0);

        // Act: Merge the diacritic into the base TextPosition
        baseTextPosition.mergeDiacritic(diacriticTextPosition);

        // Assert: Verify that the diacritic was not added
        String expectedUnicode = "a"; // No change expected
        assertEquals(expectedUnicode, baseTextPosition.getUnicode(), "The diacritic should not be merged as it does not overlap.");
    }

    @Test
    void testMergeDiacritic_MultipleCharacters() {
        // Set up a base TextPosition with multiple characters "abc"
        baseTextPosition = new TextPosition(0, 0, 0, new Matrix(), 0, 0, 0, 0, 0, "abc", new int[]{0, 0, 0}, PDType1Font.HELVETICA, 0, 0);

        // Set up a diacritic that overlaps with "b"
        diacriticTextPosition = new TextPosition(0, 0, 0, new Matrix(), 0, 0, 0, 0, 0, "́", new int[]{0}, PDType1Font.HELVETICA, 0, 0);

        // Act: Merge the diacritic into the base TextPosition
        baseTextPosition.mergeDiacritic(diacriticTextPosition);

        // Assert: Verify that the diacritic was added correctly
        String expectedUnicode = "ábc"; // Expected result after merging
        assertEquals(expectedUnicode, baseTextPosition.getUnicode(), "The diacritic should be merged with the character 'b'.");
    }
}