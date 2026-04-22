package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COSString_parseHex_Test {

    @Test
    void parseHex_validEvenLengthHexString() throws IOException {
        String hexInput = "00FF1A";
        COSString result = COSString.parseHex(hexInput);
        byte[] expectedBytes = { (byte) 0x00, (byte) 0xFF, (byte) 0x1A };
        assertArrayEquals(expectedBytes, result.getBytes());
    }

    @Test
    void parseHex_validOddLengthHexString() throws IOException {
        // The parseHex method appends a '0' if the length is odd (e.g., "F1A" becomes "F1A0").
        // The expected bytes should reflect this behavior.
        String hexInput = "F1A"; // Becomes "F1A0"
        COSString result = COSString.parseHex(hexInput);
        byte[] expectedBytes = { (byte) 0xF1, (byte) 0xA0 }; // 0xF1 is -15, 0xA0 is -96
        assertArrayEquals(expectedBytes, result.getBytes());

        hexInput = "1"; // Becomes "10"
        result = COSString.parseHex(hexInput);
        expectedBytes = new byte[] { (byte) 0x10 }; // 0x10 is 16
        assertArrayEquals(expectedBytes, result.getBytes());
    }

    @Test
    void parseHex_validHexStringWithLeadingTrailingSpaces() throws IOException {
        // The parseHex method only trims leading/trailing spaces, it does not remove internal spaces.
        // Therefore, "  00 FF 1A  " becomes "00 FF 1A", which then becomes "00 FF 1A0" due to odd length.
        // The internal spaces cause a NumberFormatException when parsing " F".
        final String hexInput1 = "  00 FF 1A  ";
        assertThrows(IOException.class, () -> COSString.parseHex(hexInput1));

        // Similarly, " F 1 A " becomes "F 1 A", then "F 1 A0".
        // The internal spaces cause a NumberFormatException when parsing " 1".
        final String hexInput2 = " F 1 A ";
        assertThrows(IOException.class, () -> COSString.parseHex(hexInput2));
    }

    @Test
    void parseHex_emptyString() throws IOException {
        String hexInput = "";
        COSString result = COSString.parseHex(hexInput);
        byte[] expectedBytes = {};
        assertArrayEquals(expectedBytes, result.getBytes());
    }

    @Test
    void parseHex_stringWithOnlySpaces() throws IOException {
        // "   " is trimmed to "", which results in an empty byte array,
        // consistent with parseHex_emptyString.
        String hexInput = "   ";
        COSString result = COSString.parseHex(hexInput);
        byte[] expectedBytes = {};
        assertArrayEquals(expectedBytes, result.getBytes());
    }

    @Test
    void parseHex_invalidHexCharacterThrowsIOException() throws Exception {
        final String hexInput1 = "0G"; // 'G' is not a valid hex character
        assertThrows(IOException.class, () -> COSString.parseHex(hexInput1));

        final String hexInput2 = "00F Z"; // 'Z' is not a valid hex character, even with spaces
        assertThrows(IOException.class, () -> COSString.parseHex(hexInput2));
    }

    @Test
    void parseHex_nullInputThrowsNullPointerException() throws Exception {
        assertThrows(NullPointerException.class, () -> COSString.parseHex((String) null));
    }
}