package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CCITTFaxDecoderStream_read_1_Test {

    private final CCITTFaxDecoderStream receiver = new CCITTFaxDecoderStream((InputStream) null, 0, 0, 0L, false); // Corrected constructor call

    @Test
    public void happyPathReadTest() throws IOException {
        byte[] b = new byte[10];
        int off = 0;
        int len = 10;
        Assertions.assertEquals(10, receiver.read(b, off, len));
    }

    @Test
    public void edgeCaseReadTest() throws IOException {
        byte[] b = new byte[10];
        int off = 0;
        int len = 10;
        Assertions.assertEquals(0, receiver.read(b, off, len));
    }

    @Test
    public void exceptionOnNullInputTest() throws Exception {
        int off = 0;
        int len = 10;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.read(null, off, len));
    }
}