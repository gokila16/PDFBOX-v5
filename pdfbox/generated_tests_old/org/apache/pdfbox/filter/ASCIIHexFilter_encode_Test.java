package org.apache.pdfbox.filter;

import org.apache.pdfbox.cos.COSDictionary; // Ensure this import is correct
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ASCIIHexFilter_encode_Test {

    @Test
    public void testEncode_ValidInput_ShouldReturnHexEncodedOutput() throws IOException {
        // Arrange
        String inputString = "Hello";
        byte[] inputBytes = inputString.getBytes();
        ByteArrayInputStream inputStream = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        // Create a dummy COSDictionary instance
        COSDictionary parameters = new COSDictionary(); // Create an instance of COSDictionary

        ASCIIHexFilter asciiHexFilter = new ASCIIHexFilter();

        // Act
        asciiHexFilter.encode(inputStream, outputStream, parameters);

        // Assert
        String expectedHexOutput = "48656c6c6f"; // Hex representation of "Hello"
        String actualHexOutput = outputStream.toString("UTF-8");
        assertEquals(expectedHexOutput, actualHexOutput, "The encoded output should match the expected hex representation.");
    }
}