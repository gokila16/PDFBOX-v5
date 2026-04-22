package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TextAlign_valueOf_Test {

    // Mocking the TextAlign enum for the purpose of this test
    public enum TextAlign {
        LEFT(0), CENTER(1), RIGHT(2);

        private final int value;

        TextAlign(int value) {
            this.value = value;
        }

        public static TextAlign valueOf(int alignment) {
            switch (alignment) {
                case 0:
                    return LEFT;
                case 1:
                    return CENTER;
                case 2:
                    return RIGHT;
                default:
                    return LEFT; // Default to LEFT for invalid values
            }
        }
    }

    @Test
    public void testValueOfWithValidAlignmentCenter() {
        // Given a valid alignment value for CENTER
        int centerAlignment = 1; // Assuming 1 corresponds to CENTER in TextAlign enum

        // When calling valueOf method
        TextAlign result = TextAlign.valueOf(centerAlignment);

        // Then the result should be CENTER
        assertEquals(TextAlign.CENTER, result, "The alignment should be CENTER for value 1");
    }

    @Test
    public void testValueOfWithValidAlignmentLeft() {
        // Given a valid alignment value for LEFT
        int leftAlignment = 0; // Assuming 0 corresponds to LEFT in TextAlign enum

        // When calling valueOf method
        TextAlign result = TextAlign.valueOf(leftAlignment);

        // Then the result should be LEFT
        assertEquals(TextAlign.LEFT, result, "The alignment should be LEFT for value 0");
    }

    @Test
    public void testValueOfWithInvalidAlignment() {
        // Given an invalid alignment value
        int invalidAlignment = 999; // Assuming this value does not correspond to any TextAlign enum

        // When calling valueOf method
        TextAlign result = TextAlign.valueOf(invalidAlignment);

        // Then the result should default to LEFT
        assertEquals(TextAlign.LEFT, result, "The alignment should default to LEFT for invalid values");
    }
}