package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class Hex_writeHexByte_Test {

    @Test
    public void testWriteHexByte() throws IOException {
        // Arrange
        byte inputByte = (byte) 0xAB; // Example byte to test
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        Hex.writeHexByte(inputByte, outputStream);

        // Assert
        byte[] expectedOutput = new byte[] { 'A', 'B' }; // Expected hex representation of 0xAB
        assertArrayEquals(expectedOutput, outputStream.toByteArray(), "The output stream should contain the correct hex representation of the byte.");
    }

    @Test
    public void testWriteHexByteNegativeValue() throws IOException {
        // Arrange
        byte inputByte = (byte) 0xFF; // Example byte to test (255 in decimal)
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        Hex.writeHexByte(inputByte, outputStream);

        // Assert
        byte[] expectedOutput = new byte[] { 'F', 'F' }; // Expected hex representation of 0xFF
        assertArrayEquals(expectedOutput, outputStream.toByteArray(), "The output stream should contain the correct hex representation of the byte.");
    }

    @Test
    public void testWriteHexByteZeroValue() throws IOException {
        // Arrange
        byte inputByte = 0x00; // Example byte to test (0 in decimal)
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        Hex.writeHexByte(inputByte, outputStream);

        // Assert
        byte[] expectedOutput = new byte[] { '0', '0' }; // Expected hex representation of 0x00
        assertArrayEquals(expectedOutput, outputStream.toByteArray(), "The output stream should contain the correct hex representation of the byte.");
    }
}