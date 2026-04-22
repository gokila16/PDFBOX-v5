package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDFont_encode_Test {

    // Create a concrete subclass of PDFont for testing
    private static class TestPDFont extends PDFont {
        @Override
        public boolean willBeSubset() {
            return false; // Implementing the abstract method
        }

        // We will not override the encode method since it's final in the superclass
    }

    private final PDFont pdfont = new TestPDFont(); // Use the concrete subclass

    @Test
    public void testEncode_ValidUnicodeString() throws IOException {
        // Given a valid Unicode string
        String inputText = "Hello, 世界"; // "Hello, World" in English and Chinese
        byte[] expectedOutput = inputText.getBytes(StandardCharsets.UTF_8); // Expected output in UTF-8

        // When encoding the string
        byte[] actualOutput = pdfont.encode(inputText);

        // Then the output should match the expected byte array
        assertArrayEquals(expectedOutput, actualOutput, "The encoded byte array does not match the expected output.");
    }

    @Test
    public void testEncode_EmptyString() throws IOException {
        // Given an empty string
        String inputText = "";

        // When encoding the string
        byte[] actualOutput = pdfont.encode(inputText);

        // Then the output should be an empty byte array
        assertArrayEquals(new byte[0], actualOutput, "The encoded byte array for an empty string should be empty.");
    }

    @Test
    public void testEncode_UnsupportedCharacter() {
        // Given a string with an unsupported character
        String inputText = "\uD83D\uDE00"; // Grinning Face emoji (may not be supported)

        // When encoding the string, then it should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> pdfont.encode(inputText), 
            "Encoding an unsupported character should throw an IllegalArgumentException.");
    }
}