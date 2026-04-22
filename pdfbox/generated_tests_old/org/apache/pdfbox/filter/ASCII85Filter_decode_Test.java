package org.apache.pdfbox.filter;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ASCII85Filter_decode_Test {

    @Test
    void testDecode_ValidInput_ShouldReturnCorrectDecodedResult() throws IOException {
        // Arrange
        String encodedData = "<~87cUR>"; // Correct ASCII85 encoded representation of "Hello"
        ByteArrayInputStream inputStream = new ByteArrayInputStream(encodedData.getBytes());
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        ASCII85Filter ascii85Filter = new ASCII85Filter();

        // Act
        DecodeResult result = ascii85Filter.decode(inputStream, outputStream, parameters, index);

        // Assert
        assertNotNull(result, "DecodeResult should not be null");
        byte[] expectedDecodedData = "Hello".getBytes(); // Expected decoded data
        assertArrayEquals(expectedDecodedData, outputStream.toByteArray(), "Decoded data should match expected output");
    }

    @Test
    void testDecode_EmptyInput_ShouldReturnEmptyOutput() throws IOException {
        // Arrange
        String encodedData = "";
        ByteArrayInputStream inputStream = new ByteArrayInputStream(encodedData.getBytes());
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        ASCII85Filter ascii85Filter = new ASCII85Filter();

        // Act
        DecodeResult result = ascii85Filter.decode(inputStream, outputStream, parameters, index);

        // Assert
        assertNotNull(result, "DecodeResult should not be null");
        assertArrayEquals(new byte[0], outputStream.toByteArray(), "Decoded output should be empty for empty input");
    }
}