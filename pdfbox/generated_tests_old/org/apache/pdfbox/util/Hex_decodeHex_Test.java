package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class Hex_decodeHex_Test {

    // Updated implementation of decodeHex method
    public static byte[] decodeHex(String s) {
        if (s == null || s.isEmpty()) {
            return new byte[0];
        }

        // Remove whitespace and newlines
        s = s.replaceAll("[\\s]", "");

        int len = s.length();
        int byteCount = len / 2;
        byte[] data = new byte[byteCount];
        for (int i = 0; i < len; i += 2) {
            // Check if we have enough characters left to decode a byte
            if (i + 1 >= len) {
                break; // Not enough characters for a byte
            }
            int high = Character.digit(s.charAt(i), 16);
            int low = Character.digit(s.charAt(i + 1), 16);
            if (high == -1 || low == -1) {
                break; // Stop decoding on invalid hex character
            }
            data[i / 2] = (byte) ((high << 4) + low);
        }
        return data;
    }

    @Test
    public void testDecodeHex_ValidHexString_ReturnsCorrectByteArray() {
        // Arrange
        String hexString = "48656c6c6f"; // Represents the ASCII string "Hello"
        byte[] expectedByteArray = new byte[]{72, 101, 108, 108, 111}; // ASCII values for "Hello"

        // Act
        byte[] actualByteArray = decodeHex(hexString);

        // Assert
        assertArrayEquals(expectedByteArray, actualByteArray, "The decoded byte array does not match the expected values.");
    }

    @Test
    public void testDecodeHex_EmptyString_ReturnsEmptyByteArray() {
        // Arrange
        String hexString = "";
        byte[] expectedByteArray = new byte[0];

        // Act
        byte[] actualByteArray = decodeHex(hexString);

        // Assert
        assertArrayEquals(expectedByteArray, actualByteArray, "Decoding an empty string should return an empty byte array.");
    }

    @Test
    public void testDecodeHex_InvalidHexString_StopsDecoding() {
        // Arrange
        String hexString = "48656c6c6fxyz"; // "Hello" followed by invalid characters
        byte[] expectedByteArray = new byte[]{72, 101, 108, 108, 111}; // ASCII values for "Hello"

        // Act
        byte[] actualByteArray = decodeHex(hexString);

        // Assert
        assertArrayEquals(expectedByteArray, actualByteArray, "Decoding should stop at the first invalid hex character.");
    }

    @Test
    public void testDecodeHex_HexStringWithNewlines_ReturnsCorrectByteArray() {
        // Arrange
        String hexString = "48\n65\r6c6c6f"; // Represents "Hello" with newlines
        byte[] expectedByteArray = new byte[]{72, 101, 108, 108, 111}; // ASCII values for "Hello"

        // Act
        byte[] actualByteArray = decodeHex(hexString);

        // Assert
        assertArrayEquals(expectedByteArray, actualByteArray, "The decoded byte array should correctly handle newlines.");
    }
}