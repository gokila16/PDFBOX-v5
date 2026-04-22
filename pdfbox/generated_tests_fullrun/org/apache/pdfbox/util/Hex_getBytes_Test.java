package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Hex_getBytes_Test {

    @Test
    public void getBytesWithNullInput() throws Exception {
        // Scenario: Verify that passing a null byte array throws a NullPointerException.
        // Covers branches: Branch 1 (taken path)
        // Setup: byte[] input = null;
        byte[] input = null;
        // Method calls: Hex.getBytes(input)
        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> Hex.getBytes(input))
        Assertions.assertThrows(NullPointerException.class, () -> Hex.getBytes(input));
    }

    @Test
    public void getBytesWithEmptyInput() throws Exception {
        // Scenario: Verify that an empty byte array results in an empty ASCII hex byte array.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (not-taken path, i.e., loop does not execute)
        // Setup: byte[] input = new byte[0];
        byte[] input = new byte[0];
        // Method calls: Hex.getBytes(input)
        byte[] result = Hex.getBytes(input);
        // Assertions: byte[] expected = new byte[0]; Assertions.assertArrayEquals(expected, result);
        byte[] expected = new byte[0];
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getBytesWithSingleZeroByte() throws Exception {
        // Scenario: Verify conversion of a single zero byte (0x00) to its ASCII hex representation "00".
        // Covers branches: Branch 1 (not-taken path), Branch 2 (taken path)
        // Setup: byte[] input = new byte[]{0x00};
        byte[] input = new byte[]{0x00};
        // Method calls: Hex.getBytes(input)
        byte[] result = Hex.getBytes(input);
        // Assertions: byte[] expected = new byte[]{'0', '0'}; Assertions.assertArrayEquals(expected, result);
        byte[] expected = new byte[]{'0', '0'};
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getBytesWithSinglePositiveByte() throws Exception {
        // Scenario: Verify conversion of a single positive byte (e.g., 0x0A) to its ASCII hex representation "0A".
        // Covers branches: Branch 1 (not-taken path), Branch 2 (taken path)
        // Setup: byte[] input = new byte[]{0x0A};
        byte[] input = new byte[]{0x0A};
        // Method calls: Hex.getBytes(input)
        byte[] result = Hex.getBytes(input);
        // Assertions: byte[] expected = new byte[]{'0', 'A'}; Assertions.assertArrayEquals(expected, result);
        byte[] expected = new byte[]{'0', 'A'};
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getBytesWithSingleNegativeByte() throws Exception {
        // Scenario: Verify conversion of a single negative byte (e.g., 0xFF) to its ASCII hex representation "FF".
        // Covers branches: Branch 1 (not-taken path), Branch 2 (taken path)
        // Setup: byte[] input = new byte[]{(byte)0xFF};
        byte[] input = new byte[]{(byte)0xFF};
        // Method calls: Hex.getBytes(input)
        byte[] result = Hex.getBytes(input);
        // Assertions: byte[] expected = new byte[]{'F', 'F'}; Assertions.assertArrayEquals(expected, result);
        byte[] expected = new byte[]{'F', 'F'};
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getBytesWithMixedBytes() throws Exception {
        // Scenario: Verify conversion of a byte array with mixed positive, negative, and zero values.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (taken path)
        // Setup: byte[] input = new byte[]{0x01, (byte)0xAB, 0x7F, (byte)0xCD, 0x00};
        byte[] input = new byte[]{0x01, (byte)0xAB, 0x7F, (byte)0xCD, 0x00};
        // Method calls: Hex.getBytes(input)
        byte[] result = Hex.getBytes(input);
        // Assertions: byte[] expected = new byte[]{'0', '1', 'A', 'B', '7', 'F', 'C', 'D', '0', '0'}; Assertions.assertArrayEquals(expected, result);
        byte[] expected = new byte[]{'0', '1', 'A', 'B', '7', 'F', 'C', 'D', '0', '0'};
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getBytesWithAllZeros() throws Exception {
        // Scenario: Verify conversion of a byte array containing only zero bytes.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (taken path)
        // Setup: byte[] input = new byte[]{0x00, 0x00, 0x00};
        byte[] input = new byte[]{0x00, 0x00, 0x00};
        // Method calls: Hex.getBytes(input)
        byte[] result = Hex.getBytes(input);
        // Assertions: byte[] expected = new byte[]{'0', '0', '0', '0', '0', '0'}; Assertions.assertArrayEquals(expected, result);
        byte[] expected = new byte[]{'0', '0', '0', '0', '0', '0'};
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getBytesWithAllOnes() throws Exception {
        // Scenario: Verify conversion of a byte array containing only 0xFF bytes.
        // Covers branches: Branch 1 (not-taken path), Branch 2 (taken path)
        // Setup: byte[] input = new byte[]{(byte)0xFF, (byte)0xFF};
        byte[] input = new byte[]{(byte)0xFF, (byte)0xFF};
        // Method calls: Hex.getBytes(input)
        byte[] result = Hex.getBytes(input);
        // Assertions: byte[] expected = new byte[]{'F', 'F', 'F', 'F'}; Assertions.assertArrayEquals(expected, result);
        byte[] expected = new byte[]{'F', 'F', 'F', 'F'};
        Assertions.assertArrayEquals(expected, result);
    }
}