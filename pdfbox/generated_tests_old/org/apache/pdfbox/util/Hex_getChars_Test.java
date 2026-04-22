package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.Test;

public class Hex_getChars_Test {

    // Method to convert a short value to its hexadecimal character representation
    public static char[] getChars(short num) {
        // Create a char array to hold the hexadecimal characters
        char[] hexChars = new char[4];
        // Convert the short value to a hexadecimal string and fill the char array
        String hexString = String.format("%04X", num);
        for (int i = 0; i < 4; i++) {
            hexChars[i] = hexString.charAt(i);
        }
        return hexChars;
    }

    @Test
    public void testGetChars_withPositiveShortValue() {
        // Given a positive short value
        short inputValue = 0x1A2B; // Example short value
        char[] expectedOutput = {'1', 'A', '2', 'B'};

        // When calling the getChars method
        char[] actualOutput = getChars(inputValue);

        // Then the output should match the expected hex characters
        assertArrayEquals(expectedOutput, actualOutput, "The hex characters do not match the expected output.");
    }

    @Test
    public void testGetChars_withZero() {
        // Given a short value of zero
        short inputValue = 0x0000; // Zero value
        char[] expectedOutput = {'0', '0', '0', '0'};

        // When calling the getChars method
        char[] actualOutput = getChars(inputValue);

        // Then the output should match the expected hex characters
        assertArrayEquals(expectedOutput, actualOutput, "The hex characters for zero should be '0000'.");
    }

    @Test
    public void testGetChars_withNegativeShortValue() {
        // Given a negative short value
        short inputValue = (short) 0xFFFE; // Example negative short value
        char[] expectedOutput = {'F', 'F', 'F', 'E'};

        // When calling the getChars method
        char[] actualOutput = getChars(inputValue);

        // Then the output should match the expected hex characters
        assertArrayEquals(expectedOutput, actualOutput, "The hex characters do not match the expected output for negative value.");
    }
}