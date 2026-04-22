package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

class PDSimpleFont_hasExplicitWidth_Test {

    private PDSimpleFont simpleFont;

    @BeforeEach
    void setUp() {
        // Create a COSDictionary to simulate the font dictionary
        COSDictionary fontDictionary = new COSDictionary();
        fontDictionary.setInt(COSName.FIRST_CHAR, 32); // ASCII space character
        fontDictionary.setInt(COSName.LAST_CHAR, 32); // Set LAST_CHAR to match FIRST_CHAR for simplicity
        fontDictionary.setItem(COSName.WIDTHS, new COSArray(Arrays.asList(new COSNumber(500)))); // Placeholder for width array

        // Create a simple font instance with the font dictionary
        simpleFont = new PDSimpleFont(fontDictionary) {
            @Override
            public List<Integer> getWidths() {
                return Arrays.asList(500); // Example widths for characters
            }

            @Override
            public PDFont getFontBoxFont() {
                return null; // Return null or a mock if needed
            }
        };
    }

    @Test
    void testHasExplicitWidth_WithValidCode_ReturnsTrue() throws IOException {
        int validCode = 32; // Corresponds to the space character
        boolean result = simpleFont.hasExplicitWidth(validCode);
        assertTrue(result, "Expected hasExplicitWidth to return true for valid code 32.");
    }

    @Test
    void testHasExplicitWidth_WithCodeBelowFirstChar_ReturnsFalse() throws IOException {
        int codeBelowFirstChar = 31; // One less than FIRST_CHAR
        boolean result = simpleFont.hasExplicitWidth(codeBelowFirstChar);
        assertFalse(result, "Expected hasExplicitWidth to return false for code below FIRST_CHAR.");
    }

    @Test
    void testHasExplicitWidth_WithCodeAboveLastChar_ReturnsFalse() throws IOException {
        int codeAboveLastChar = 33; // One more than LAST_CHAR
        boolean result = simpleFont.hasExplicitWidth(codeAboveLastChar);
        assertFalse(result, "Expected hasExplicitWidth to return false for code above last character.");
    }

    @Test
    void testHasExplicitWidth_WithCodeInRange_ReturnsTrue() throws IOException {
        int codeInRange = 32; // Corresponds to the space character
        boolean result = simpleFont.hasExplicitWidth(codeInRange);
        assertTrue(result, "Expected hasExplicitWidth to return true for code in range.");
    }
}