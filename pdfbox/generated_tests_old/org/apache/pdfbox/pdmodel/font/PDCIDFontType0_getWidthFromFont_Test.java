package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDCIDFontType0_getWidthFromFont_Test {

    private PDCIDFontType0 cidFont;
    private int testCode;
    private float expectedWidth;

    @BeforeEach
    void setUp() {
        // Initialize the PDCIDFontType0 object and set up any necessary mocks
        cidFont = mock(PDCIDFontType0.class);
        testCode = 100; // Example code point
        expectedWidth = 12.5f; // Example expected width

        // Mock the behavior of the methods used in getWidthFromFont
        when(cidFont.codeToCID(testCode)).thenReturn(1);
        // Mocking the behavior of getWidthFromFont directly
        when(cidFont.getWidthFromFont(testCode)).thenCallRealMethod();
    }

    @Test
    void testGetWidthFromFont_WithValidCode_ReturnsCorrectWidth() throws IOException {
        // Act
        float actualWidth = cidFont.getWidthFromFont(testCode);

        // Assert
        assertEquals(expectedWidth, actualWidth, "The width returned from the font should match the expected width.");
    }

    @Test
    void testGetWidthFromFont_WithNullFont_ReturnsDefaultWidth() throws IOException {
        // Set up the scenario where cidFont is not properly initialized
        when(cidFont.codeToCID(testCode)).thenReturn(-1); // Simulate no valid CID

        // Assuming a default width of 0.0f when no font is available
        float defaultWidth = 0.0f;

        // Act
        float actualWidth = cidFont.getWidthFromFont(testCode);

        // Assert
        assertEquals(defaultWidth, actualWidth, "The width should be 0.0f when no font is available.");
    }
}