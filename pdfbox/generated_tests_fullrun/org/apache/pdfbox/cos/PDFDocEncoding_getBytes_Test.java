package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

public class PDFDocEncoding_getBytes_Test {

    @Test
    public void getBytes_emptyString_returnsEmptyByteArray() throws Exception {
        String text = "";
        byte[] result = PDFDocEncoding.getBytes(text);
        Assertions.assertArrayEquals(new byte[0], result);
    }

    @Test
    public void getBytes_stringWithAllMappedCharacters_returnsCorrectBytes() throws Exception {
        String text = "Hello";
        // Assuming 'H', 'e', 'l', 'o' are mapped to their respective PDFDocEncoding bytes.
        byte[] expectedBytes = new byte[] { (byte)0x48, (byte)0x65, (byte)0x6C, (byte)0x6C, (byte)0x6F }; 
        byte[] result = PDFDocEncoding.getBytes(text);
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    public void getBytes_stringWithUnmappedCharacters_returnsZeroForUnmapped() throws Exception {
        String text = "A\u1234B";
        // Assuming 'A', 'B' are mapped, and '\u1234' is not.
        byte[] expectedBytes = new byte[] { (byte)0x41, (byte)0x00, (byte)0x42 }; 
        byte[] result = PDFDocEncoding.getBytes(text);
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    public void getBytes_stringWithOnlyUnmappedCharacters_returnsAllZeros() throws Exception {
        String text = "\uFFFF\uFFFE";
        // Assuming '\uFFFF' and '\uFFFE' are not mapped.
        byte[] expectedBytes = new byte[] { (byte)0x00, (byte)0x00 };
        byte[] result = PDFDocEncoding.getBytes(text);
        Assertions.assertArrayEquals(expectedBytes, result);
    }
}