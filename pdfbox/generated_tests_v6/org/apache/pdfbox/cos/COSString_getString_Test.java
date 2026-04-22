package org.apache.pdfbox.cos;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class COSString_getString_Test {

    public String getString(byte[] bytes) {
        // text string - BOM indicates Unicode
        if (bytes.length >= 2) {
            if ((bytes[0] & 0xff) == 0xFE && (bytes[1] & 0xff) == 0xFF) {
                // UTF-16BE
                return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16BE);
            } else if ((bytes[0] & 0xff) == 0xFF && (bytes[1] & 0xff) == 0xFE) {
                // UTF-16LE - not in the PDF spec!
                return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16LE);
            }
        }

        // otherwise use PDFDocEncoding
        return PDFDocEncoding.toString(bytes);
    }

    @Test
    public void testGetStringWithUTF16BE() throws Exception {
        byte[] bytes = new byte[] {(byte) 0xFE, (byte) 0xFF, (byte) 'H', (byte) 0x00, (byte) 'i', (byte) 0x00};
        String result = getString(bytes);
        assertEquals("Hi", result);
    }

    @Test
    public void testGetStringWithUTF16LE() throws Exception {
        byte[] bytes = new byte[] {(byte) 0xFF, (byte) 0xFE, (byte) 'H', (byte) 0x00, (byte) 'i', (byte) 0x00};
        String result = getString(bytes);
        assertEquals("Hi", result);
    }

    @Test
    public void testGetStringWithPDFDocEncoding() throws Exception {
        byte[] bytes = PDFDocEncoding.getBytes("Hello");
        String result = getString(bytes);
        assertEquals("Hello", result);
    }
}