package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class Hex_getBytes_Test {

    @Test
    public void testGetBytes_withTypicalInput() {
        // Given a byte array with known values
        byte[] inputBytes = new byte[]{0x0A, 0x1B, 0x2C, 0x3D};
        
        // When calling the getBytes method
        byte[] resultBytes = Hex.getBytes(inputBytes);
        
        // Then the result should match the expected ASCII hex encoding
        byte[] expectedBytes = new byte[]{
            '0', 'A', // 0x0A
            '1', 'B', // 0x1B
            '2', 'C', // 0x2C
            '3', 'D'  // 0x3D
        };
        
        assertArrayEquals(expectedBytes, resultBytes, "The ASCII hex encoding of the input bytes is incorrect.");
    }

    @Test
    public void testGetBytes_withEmptyInput() {
        // Given an empty byte array
        byte[] inputBytes = new byte[]{};
        
        // When calling the getBytes method
        byte[] resultBytes = Hex.getBytes(inputBytes);
        
        // Then the result should also be an empty byte array
        byte[] expectedBytes = new byte[]{};
        
        assertArrayEquals(expectedBytes, resultBytes, "The result for an empty input should also be an empty array.");
    }

    @Test
    public void testGetBytes_withSingleByteInput() {
        // Given a byte array with a single value
        byte[] inputBytes = new byte[]{0x5E}; // ASCII for '^'
        
        // When calling the getBytes method
        byte[] resultBytes = Hex.getBytes(inputBytes);
        
        // Then the result should match the expected ASCII hex encoding
        byte[] expectedBytes = new byte[]{
            '5', 'E' // 0x5E
        };
        
        assertArrayEquals(expectedBytes, resultBytes, "The ASCII hex encoding of the single input byte is incorrect.");
    }
}