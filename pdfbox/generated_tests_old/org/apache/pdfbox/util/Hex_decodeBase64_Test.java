package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Hex_decodeBase64_Test {

    @Test
    public void testDecodeBase64_ValidBase64String() {
        // Arrange
        String base64Input = "SGVsbG8gV29ybGQ="; // "Hello World" in Base64
        byte[] expectedOutput = "Hello World".getBytes();

        // Act
        byte[] actualOutput = Hex.decodeBase64(base64Input);

        // Assert
        assertArrayEquals(expectedOutput, actualOutput, "The decoded byte array should match the expected output.");
    }

    @Test
    public void testDecodeBase64_ValidBase64StringWithSpaces() {
        // Arrange
        String base64InputWithSpaces = "SGVsbG8gIFdvcmxkIA=="; // "Hello World " in Base64 with a space at the end
        byte[] expectedOutput = "Hello World ".getBytes(); // Note the space at the end

        // Act
        byte[] actualOutput = Hex.decodeBase64(base64InputWithSpaces);

        // Assert
        assertArrayEquals(expectedOutput, actualOutput, "The decoded byte array should match the expected output.");
    }

    @Test
    public void testDecodeBase64_InvalidBase64String() {
        // Arrange
        String invalidBase64Input = "InvalidBase64!";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Hex.decodeBase64(invalidBase64Input);
        }, "Decoding an invalid base64 string should throw an IllegalArgumentException.");
    }

    @Test
    public void testDecodeBase64_EmptyString() {
        // Arrange
        String emptyBase64Input = "";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            Hex.decodeBase64(emptyBase64Input);
        }, "Decoding an empty base64 string should throw an IllegalArgumentException.");
    }
}