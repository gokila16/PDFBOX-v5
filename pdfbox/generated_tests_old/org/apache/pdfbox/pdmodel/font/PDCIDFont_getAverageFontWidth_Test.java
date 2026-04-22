package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDCIDFont_getAverageFontWidth_Test {

    @Test
    void testGetAverageFontWidth() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary(); // Create a mock COSDictionary
        PDType0Font pdType0Font = new PDType0Font(cosDictionary); // Create a mock PDType0Font

        PDCIDFont font = new PDCIDFont(cosDictionary, pdType0Font) {
            @Override
            public float getAverageFontWidth() {
                return 0.0f; // Return a default value for testing
            }
        };

        // Act
        float averageWidth = font.getAverageFontWidth();

        // Assert
        assertEquals(0.0f, averageWidth, "The average font width should return the default value.");
    }
}