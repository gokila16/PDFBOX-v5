package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

public class Hex_getCharsUTF16BE_Test {

    @Test
    public void testGetCharsUTF16BE_withSimpleString() {
        // Given a simple string
        String inputText = "ab";
        
        // When converting to hex in UTF16-BE format
        char[] expectedHex = new char[]{'0', '0', '6', '1', '0', '0', '6', '2'};
        char[] actualHex = Hex_getCharsUTF16BE.getCharsUTF16BE(inputText);
        
        // Then the result should match the expected hex representation
        assertArrayEquals(expectedHex, actualHex, "The hex representation of 'ab' should match the expected value.");
    }

    @Test
    public void testGetCharsUTF16BE_withEmptyString() {
        // Given an empty string
        String inputText = "";
        
        // When converting to hex in UTF16-BE format
        char[] expectedHex = new char[]{};
        char[] actualHex = Hex_getCharsUTF16BE.getCharsUTF16BE(inputText);
        
        // Then the result should be an empty array
        assertArrayEquals(expectedHex, actualHex, "The hex representation of an empty string should be an empty array.");
    }

    @Test
    public void testGetCharsUTF16BE_withSpecialCharacters() {
        // Given a string with special characters
        String inputText = "你好"; // "Hello" in Chinese
        
        // When converting to hex in UTF16-BE format
        char[] expectedHex = new char[]{'0', '4', 'f', '6', '0', '4', 'f', '7'};
        char[] actualHex = Hex_getCharsUTF16BE.getCharsUTF16BE(inputText);
        
        // Then the result should match the expected hex representation
        assertArrayEquals(expectedHex, actualHex, "The hex representation of '你好' should match the expected value.");
    }
}