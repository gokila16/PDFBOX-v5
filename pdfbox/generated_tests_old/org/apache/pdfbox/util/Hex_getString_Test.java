package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Hex_getString_Test {

    @Test
    public void testGetString_withValidByteArray() {
        // Arrange
        byte[] inputBytes = new byte[]{0x0F, 0x1A, 0x2B, 0x3C, 0x4D, 0x5E, 0x6F, 0x7E};
        
        // Act
        String result = Hex.getString(inputBytes);
        
        // Assert
        assertEquals("0F1A2B3C4D5E6F7E", result, "The hex string representation of the byte array is incorrect.");
    }

    @Test
    public void testGetString_withEmptyByteArray() {
        // Arrange
        byte[] inputBytes = new byte[]{};
        
        // Act
        String result = Hex.getString(inputBytes);
        
        // Assert
        assertEquals("", result, "The hex string representation of an empty byte array should be an empty string.");
    }

    @Test
    public void testGetString_withSingleByte() {
        // Arrange
        byte[] inputBytes = new byte[]{0x1F};
        
        // Act
        String result = Hex.getString(inputBytes);
        
        // Assert
        assertEquals("1F", result, "The hex string representation of the single byte should be '1F'.");
    }

    @Test
    public void testGetString_withNegativeByte() {
        // Arrange
        byte[] inputBytes = new byte[]{-1}; // This represents 0xFF in hex
        
        // Act
        String result = Hex.getString(inputBytes);
        
        // Assert
        assertEquals("FF", result, "The hex string representation of the byte -1 should be 'FF'.");
    }
}