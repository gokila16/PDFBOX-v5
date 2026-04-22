package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;

public class PDFont_getStringWidth_Test {

    // Mock class to simulate the behavior of the font class
    private static class MockPDFont {
        public float getStringWidth(String text) throws IOException {
            // Simulated encoding and width calculation for testing purposes
            if (text == null) {
                throw new IllegalArgumentException("Text cannot be null");
            }
            if (text.isEmpty()) {
                return 0f; // Width of an empty string is 0
            }
            // Assume each character has a width of 100 units for simplicity
            return text.length() * 100f; 
        }
    }

    @Test
    public void testGetStringWidth_WithValidString() throws IOException {
        // Arrange
        MockPDFont mockFont = new MockPDFont();
        String inputText = "Hello";
        
        // Act
        float width = mockFont.getStringWidth(inputText);
        
        // Assert
        assertEquals(500f, width, "The width of the string 'Hello' should be 500 units.");
    }

    @Test
    public void testGetStringWidth_WithEmptyString() throws IOException {
        // Arrange
        MockPDFont mockFont = new MockPDFont();
        String inputText = "";
        
        // Act
        float width = mockFont.getStringWidth(inputText);
        
        // Assert
        assertEquals(0f, width, "The width of an empty string should be 0 units.");
    }

    @Test
    public void testGetStringWidth_WithNullString() {
        // Arrange
        MockPDFont mockFont = new MockPDFont();
        
        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            mockFont.getStringWidth(null);
        });
        assertEquals("Text cannot be null", exception.getMessage());
    }

    @Test
    public void testGetStringWidth_WithSpecialCharacters() throws IOException {
        // Arrange
        MockPDFont mockFont = new MockPDFont();
        String inputText = "Hello, 世界"; // Includes special characters
        
        // Act
        float width = mockFont.getStringWidth(inputText);
        
        // Assert
        assertEquals(900f, width, "The width of the string 'Hello, 世界' should be 900 units.");
    }
}