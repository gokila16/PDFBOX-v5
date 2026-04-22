package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class COSString_parseHex_Test {

    @Test
    void testParseHex_ValidEvenLengthHex() throws IOException {
        // Given a valid hex string
        String validHex = "48656c6c6f"; // Represents "Hello" in hex

        // When parsing the hex string
        COSString result = COSString.parseHex(validHex);

        // Then the resulting byte array should match the expected byte array
        byte[] expectedBytes = "Hello".getBytes();
        assertArrayEquals(expectedBytes, result.getBytes());
    }

    @Test
    void testParseHex_ValidOddLengthHex() throws IOException {
        // Given a valid hex string with odd length
        String validOddHex = "48656c6c6f2"; // Represents "Hello" followed by the byte value of '2'

        // When parsing the hex string
        COSString result = COSString.parseHex(validOddHex);

        // Then the resulting byte array should match the expected byte array
        // The expected output should be "Hello" followed by the byte value of 2
        byte[] expectedBytes = new byte[] { 'H', 'e', 'l', 'l', 'o', 2 }; // 2 is the byte value, not the character '2'
        assertArrayEquals(expectedBytes, result.getBytes());
    }

    @Test
    void testParseHex_InvalidHex_ThrowsIOException() {
        // Given an invalid hex string
        String invalidHex = "48656g6c6f"; // 'g' is not a valid hex character

        // When parsing the hex string, then it should throw an IOException
        assertThrows(IOException.class, () -> {
            COSString.parseHex(invalidHex);
        });
    }

    @Test
    void testParseHex_EmptyString_ReturnsEmptyCOSString() throws IOException {
        // Given an empty hex string
        String emptyHex = "";

        // When parsing the hex string
        COSString result = COSString.parseHex(emptyHex);

        // Then the resulting byte array should be empty
        assertArrayEquals(new byte[0], result.getBytes());
    }
}