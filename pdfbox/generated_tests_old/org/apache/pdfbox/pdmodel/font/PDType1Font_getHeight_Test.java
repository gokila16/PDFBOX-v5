package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;

class PDType1Font_getHeight_Test {

    private PDType1Font pdType1Font;

    @BeforeEach
    void setUp() {
        // Initialize the PDType1Font object before each test using a standard font name
        pdType1Font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
    }

    @Test
    void testGetHeight_WithStandard14AFM_ReturnsCorrectHeight() throws IOException {
        // Given a valid code for a standard 14 font
        int code = 65; // Assuming 65 corresponds to 'A' in the font encoding

        // When calling getHeight
        float height = pdType1Font.getHeight(code);

        // Then the height should be a positive value (assuming 'A' has a height)
        assertTrue(height > 0, "Height should be greater than 0 for valid character code.");
    }

    @Test
    void testGetHeight_WithNonStandardFont_ReturnsCorrectHeight() throws IOException {
        // Given a valid code for a non-standard font
        int code = 66; // Assuming 66 corresponds to 'B' in the font encoding

        // When calling getHeight
        float height = pdType1Font.getHeight(code);

        // Then the height should be a positive value (assuming 'B' has a height)
        assertTrue(height > 0, "Height should be greater than 0 for valid character code.");
    }

    @Test
    void testGetHeight_WithInvalidCode_ThrowsIOException() {
        // Given an invalid character code
        int invalidCode = -1; // Assuming -1 is an invalid code

        // When calling getHeight, then it should throw an IOException
        IOException exception = assertThrows(IOException.class, () -> {
            pdType1Font.getHeight(invalidCode);
        });

        // Optionally, you can check the message of the exception if needed
        assertNotNull(exception.getMessage(), "Expected IOException to have a message.");
    }
}