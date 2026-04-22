package org.apache.pdfbox.filter;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream; // Importing InputStream

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class IdentityFilter_decode_Test {

    @Test
    void testDecode_CopiesDataCorrectly() throws IOException {
        // Arrange
        byte[] inputData = "Hello, PDFBox!".getBytes();
        InputStream inputStream = new ByteArrayInputStream(inputData);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0; // Not used in the method, but required by the signature

        IdentityFilter identityFilter = new IdentityFilter();

        // Act
        DecodeResult result = identityFilter.decode(inputStream, outputStream, parameters, index);

        // Assert
        assertNotNull(result, "DecodeResult should not be null");
        assertArrayEquals(inputData, outputStream.toByteArray(), "Output data should match input data");
    }
}