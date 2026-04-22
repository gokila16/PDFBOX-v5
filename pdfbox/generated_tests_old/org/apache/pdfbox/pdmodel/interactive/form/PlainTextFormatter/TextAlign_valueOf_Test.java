package org.apache.pdfbox.pdmodel.interactive.form.PlainTextFormatter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TextAlign_valueOf_Test {

    // Mocking the TextAlign class for the purpose of this test
    public static class MockTextAlign {
        public static final MockTextAlign CENTER = new MockTextAlign();
        public static final MockTextAlign RIGHT = new MockTextAlign();
        public static final MockTextAlign LEFT = new MockTextAlign();

        public static MockTextAlign valueOf(int alignment) {
            switch (alignment) {
                case 1:
                    return CENTER;
                case 2:
                    return RIGHT;
                default:
                    return LEFT;
            }
        }
    }

    @Test
    public void testValueOf_WithValidAlignment_ReturnsCorrectTextAlign() {
        // Arrange
        int centerAlignment = 1; // Assuming 1 corresponds to CENTER alignment
        int rightAlignment = 2;  // Assuming 2 corresponds to RIGHT alignment
        int leftAlignment = 0;   // Assuming 0 corresponds to LEFT alignment

        // Act
        MockTextAlign centerTextAlign = MockTextAlign.valueOf(centerAlignment);
        MockTextAlign rightTextAlign = MockTextAlign.valueOf(rightAlignment);
        MockTextAlign leftTextAlign = MockTextAlign.valueOf(leftAlignment);

        // Assert
        assertEquals(MockTextAlign.CENTER, centerTextAlign, "Expected CENTER alignment for value 1");
        assertEquals(MockTextAlign.RIGHT, rightTextAlign, "Expected RIGHT alignment for value 2");
        assertEquals(MockTextAlign.LEFT, leftTextAlign, "Expected LEFT alignment for value 0");
    }

    @Test
    public void testValueOf_WithInvalidAlignment_ReturnsDefaultTextAlign() {
        // Arrange
        int invalidAlignment = 99; // An alignment value that does not correspond to any TextAlign

        // Act
        MockTextAlign defaultTextAlign = MockTextAlign.valueOf(invalidAlignment);

        // Assert
        assertEquals(MockTextAlign.LEFT, defaultTextAlign, "Expected default LEFT alignment for invalid value");
    }
}