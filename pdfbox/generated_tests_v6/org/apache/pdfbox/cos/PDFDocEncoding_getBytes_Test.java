package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFDocEncoding_getBytes_Test {

    @Test
    public void testGetBytesHappyPath() throws Exception {
        String text = "Hello";
        byte[] result = PDFDocEncoding.getBytes(text);
        Assertions.assertArrayEquals(new byte[]{72, 101, 108, 108, 111}, result);
    }

    @Test
    public void testGetBytesEdgeCase() throws Exception {
        String text = "";
        byte[] result = PDFDocEncoding.getBytes(text);
        Assertions.assertArrayEquals(new byte[]{}, result);
    }

    @Test
    public void testGetBytesNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> PDFDocEncoding.getBytes((String) null));
    }
}