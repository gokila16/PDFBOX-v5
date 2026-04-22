package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class PDFDocEncoding_getBytes_Test {

    @Test
    public void testGetBytes_withValidString() {
        // Arrange
        String inputText = "Hello";
        byte[] expectedOutput = new byte[] { (byte) 72, (byte) 101, (byte) 108, (byte) 108, (byte) 111 }; // Correct byte values for "Hello"

        // Act
        byte[] actualOutput = PDFDocEncoding.getBytes(inputText);

        // Assert
        assertArrayEquals(expectedOutput, actualOutput, "The byte array returned by getBytes does not match the expected output.");
    }

    @Test
    public void testGetBytes_withEmptyString() {
        // Arrange
        String inputText = "";
        byte[] expectedOutput = new byte[0]; // An empty string should return an empty byte array

        // Act
        byte[] actualOutput = PDFDocEncoding.getBytes(inputText);

        // Assert
        assertArrayEquals(expectedOutput, actualOutput, "The byte array returned for an empty string should be empty.");
    }

    @Test
    public void testGetBytes_withSpecialCharacters() {
        // Arrange
        String inputText = "©";
        byte[] expectedOutput = new byte[] { (byte) 169 }; // Correct byte value for the copyright symbol

        // Act
        byte[] actualOutput = PDFDocEncoding.getBytes(inputText);

        // Assert
        assertArrayEquals(expectedOutput, actualOutput, "The byte array returned for special characters does not match the expected output.");
    }
}