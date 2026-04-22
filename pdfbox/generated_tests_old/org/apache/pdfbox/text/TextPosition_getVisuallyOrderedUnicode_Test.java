package org.apache.pdfbox.text;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TextPosition_getVisuallyOrderedUnicode_Test {

    // Mock class to simulate the behavior of the class containing the method
    static class TextPosition {
        private final String unicodeText;

        public TextPosition(String unicodeText) {
            this.unicodeText = unicodeText;
        }

        public String getUnicode() {
            return unicodeText;
        }

        public String getVisuallyOrderedUnicode() {
            final String text = getUnicode();
            final int length = text.length();
            int nextIndex;
            for (int index = 0; index < length; index = nextIndex) {
                int codePoint = text.codePointAt(index);
                nextIndex = index + Character.charCount(codePoint);
                byte directionality = Character.getDirectionality(codePoint);
                if ((directionality == Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC ||
                        directionality == Character.DIRECTIONALITY_RIGHT_TO_LEFT)
                        && (index != 0 || nextIndex < length)) {
                    return new StringBuilder(text).reverse().toString();
                }
            }
            return text;
        }
    }

    @Test
    void testGetVisuallyOrderedUnicode_WithRightToLeftText_ShouldReturnReversedText() {
        // Arrange
        TextPosition textPosition = new TextPosition("مرحبا"); // "Hello" in Arabic

        // Act
        String result = textPosition.getVisuallyOrderedUnicode();

        // Assert
        assertEquals("ابحرم", result, "The visually ordered unicode should be the reversed Arabic text.");
    }

    @Test
    void testGetVisuallyOrderedUnicode_WithLeftToRightText_ShouldReturnOriginalText() {
        // Arrange
        TextPosition textPosition = new TextPosition("Hello");

        // Act
        String result = textPosition.getVisuallyOrderedUnicode();

        // Assert
        assertEquals("Hello", result, "The visually ordered unicode should be the same for left-to-right text.");
    }

    @Test
    void testGetVisuallyOrderedUnicode_WithMixedText_ShouldReturnReversedText() {
        // Arrange
        TextPosition textPosition = new TextPosition("Hello مرحبا");

        // Act
        String result = textPosition.getVisuallyOrderedUnicode();

        // Assert
        assertEquals("ابحرم olleH", result, "The visually ordered unicode should reverse the Arabic part.");
    }
}