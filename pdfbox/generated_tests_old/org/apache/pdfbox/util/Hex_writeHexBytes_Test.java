package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Hex_writeHexBytes_Test {

    @Test
    public void testWriteHexBytes_withValidByteArray() throws IOException {
        // Arrange
        byte[] inputBytes = new byte[]{0x0A, 0x1B, 0x2C, 0x3D}; // Example byte array
        OutputStream outputStream = new ByteArrayOutputStream();

        // Act
        Hex.writeHexBytes(inputBytes, outputStream);
        
        // Convert the output stream to a string for verification
        String outputHex = outputStream.toString();

        // Assert
        // Expected hex representation: "0A1B2C3D"
        assertEquals("0A1B2C3D", outputHex);
    }

    @Test
    public void testWriteHexBytes_withEmptyByteArray() throws IOException {
        // Arrange
        byte[] inputBytes = new byte[]{}; // Empty byte array
        OutputStream outputStream = new ByteArrayOutputStream();

        // Act
        Hex.writeHexBytes(inputBytes, outputStream);
        
        // Convert the output stream to a string for verification
        String outputHex = outputStream.toString();

        // Assert
        // Expected hex representation: ""
        assertEquals("", outputHex);
    }

    @Test
    public void testWriteHexBytes_withNegativeByteValues() throws IOException {
        // Arrange
        byte[] inputBytes = new byte[]{-1, -2, -3}; // Example byte array with negative values
        OutputStream outputStream = new ByteArrayOutputStream();

        // Act
        Hex.writeHexBytes(inputBytes, outputStream);
        
        // Convert the output stream to a string for verification
        String outputHex = outputStream.toString();

        // Assert
        // Expected hex representation: "FFFEFD"
        assertEquals("FFFEFD", outputHex);
    }
}