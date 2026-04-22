package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDType1Font_getAverageFontWidth_Test {

    private PDType1Font pdType1Font;

    @BeforeEach
    void setUp() {
        // Create a PDType1Font instance using a valid constructor
        // Assuming there is a constructor that takes a String for the font name
        pdType1Font = new PDType1Font("Helvetica"); // Use a valid font name as a string
    }

    @Test
    void testGetAverageFontWidth() {
        // Act
        float actualAverageWidth = pdType1Font.getAverageFontWidth();

        // Assert
        // Assuming a default average width for Helvetica, you may need to adjust this value
        float expectedAverageWidth = 500.0f; // Replace with the actual expected value
        assertEquals(expectedAverageWidth, actualAverageWidth, "The average font width should match the expected value.");
    }
}