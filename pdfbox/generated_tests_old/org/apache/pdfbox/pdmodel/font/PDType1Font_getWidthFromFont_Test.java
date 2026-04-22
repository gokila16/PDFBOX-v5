package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDType1Font_getWidthFromFont_Test {

    private PDType1Font pdType1Font;

    @BeforeEach
    void setUp() {
        // Initialize PDType1Font with a valid FontName
        pdType1Font = new PDType1Font(Standard14Fonts.FontName.HELVETICA); // Use a valid font name
    }

    @Test
    void testGetWidthFromFont_WithValidCode_ReturnsDefaultWidth() throws IOException {
        int characterCode = 65; // ASCII code for 'A'
        float expectedWidth = 600f; // Assuming this is the default width for 'A'

        // Call the method under test
        float actualWidth = pdType1Font.getWidthFromFont(characterCode);

        // Assert that the returned width is as expected
        assertEquals(expectedWidth, actualWidth, "The width returned for character 'A' should match the expected width.");
    }

    @Test
    void testGetWidthFromFont_WithNotDefCode_ReturnsDefaultWidth() throws IOException {
        int notDefCode = 0; // Assuming 0 is the code for .notdef
        float expectedDefaultWidth = 250f; // Assuming this is the default width for .notdef

        // Call the method under test
        float actualWidth = pdType1Font.getWidthFromFont(notDefCode);

        // Assert that the returned width is the default width for .notdef
        assertEquals(expectedDefaultWidth, actualWidth, "The width returned for .notdef should be the default width of 250.");
    }
}