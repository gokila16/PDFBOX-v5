package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSString_parseHex_Test {

    @Test
    public void parseHex_validHexString_returnsCOSString() throws IOException {
        String hex = "48656c6c6f"; // Represents "Hello" in hex
        COSString result = COSString.parseHex(hex);
        Assertions.assertArrayEquals("Hello".getBytes(StandardCharsets.ISO_8859_1), result.getBytes());
    }

    @Test
    public void parseHex_oddLengthHexString_appendsZero() throws IOException {
        String hex = "48656c6c6f1"; // Represents "Hello" with an extra '1'
        COSString result = COSString.parseHex(hex);
        Assertions.assertArrayEquals("Hello".getBytes(StandardCharsets.ISO_8859_1), result.getBytes());
    }

    @Test
    public void parseHex_invalidHexString_throwsIOException() {
        String hex = "GHIJKL"; // Invalid hex characters
        Assertions.assertThrows(IOException.class, () -> COSString.parseHex(hex));
    }
}