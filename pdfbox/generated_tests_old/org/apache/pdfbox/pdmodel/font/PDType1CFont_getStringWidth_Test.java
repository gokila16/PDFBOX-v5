package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDType1CFont_getStringWidth_Test {

    private PDType1CFont font;

    @BeforeEach
    void setUp() {
        // Initialize the font object with a new COSDictionary
        COSDictionary cosDictionary = new COSDictionary();
        font = new PDType1CFont(cosDictionary);
    }

    @Test
    void testGetStringWidth_WithValidString_ReturnsCorrectWidth() {
        // Arrange
        String testString = "Hello";
        float expectedWidth = 100.0f; // Replace with the actual expected width based on the font

        // Act
        float actualWidth = 0;
        try {
            actualWidth = font.getStringWidth(testString);
        } catch (IOException e) {
            fail("IOException should not have been thrown for a valid string.");
        }

        // Assert
        assertEquals(expectedWidth, actualWidth, "The calculated string width should match the expected width.");
    }

    @Test
    void testGetStringWidth_WithInvalidGlyph_ThrowsIllegalArgumentException() {
        // Arrange
        String invalidString = "InvalidGlyph"; // Assuming this string contains a glyph not in the font

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            font.getStringWidth(invalidString);
        });

        assertTrue(exception.getMessage().contains("is not available in font"), 
                   "An IllegalArgumentException should be thrown for invalid glyphs.");
    }
}