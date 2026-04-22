package org.apache.pdfbox.filter;

import org.apache.pdfbox.cos.COSDictionary; // Importing COSDictionary
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ASCIIHexFilter_decode_Test {

    private ASCIIHexFilter asciiHexFilter;
    private COSDictionary parameters;

    @BeforeEach
    void setUp() {
        asciiHexFilter = new ASCIIHexFilter();
        parameters = Mockito.mock(COSDictionary.class);
    }

    @Test
    void testDecode_ValidHexInput_ShouldReturnCorrectDecodedBytes() throws IOException {
        // Arrange
        String hexInput = "48656C6C6F"; // Hex for "Hello"
        ByteArrayInputStream inputStream = new ByteArrayInputStream(hexInput.getBytes());
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        DecodeResult result = asciiHexFilter.decode(inputStream, outputStream, parameters, 0);

        // Assert
        assertNotNull(result, "DecodeResult should not be null");
        byte[] expectedOutput = "Hello".getBytes();
        assertArrayEquals(expectedOutput, outputStream.toByteArray(), "Decoded bytes should match expected output");
    }

    @Test
    void testDecode_ValidHexInputWithWhitespace_ShouldReturnCorrectDecodedBytes() throws IOException {
        // Arrange
        String hexInputWithWhitespace = "48 65 6C 6C 6F"; // Hex for "Hello" with spaces
        ByteArrayInputStream inputStream = new ByteArrayInputStream(hexInputWithWhitespace.getBytes());
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        DecodeResult result = asciiHexFilter.decode(inputStream, outputStream, parameters, 0);

        // Assert
        assertNotNull(result, "DecodeResult should not be null");
        byte[] expectedOutput = "Hello".getBytes();
        assertArrayEquals(expectedOutput, outputStream.toByteArray(), "Decoded bytes should match expected output");
    }

    @Test
    void testDecode_IncompleteHexInput_ShouldHandleGracefully() throws IOException {
        // Arrange
        String incompleteHexInput = "48656C"; // Incomplete hex for "Hel"
        ByteArrayInputStream inputStream = new ByteArrayInputStream(incompleteHexInput.getBytes());
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        DecodeResult result = asciiHexFilter.decode(inputStream, outputStream, parameters, 0);

        // Assert
        assertNotNull(result, "DecodeResult should not be null");
        byte[] expectedOutput = "Hel".getBytes();
        assertArrayEquals(expectedOutput, outputStream.toByteArray(), "Decoded bytes should match expected output");
    }
}