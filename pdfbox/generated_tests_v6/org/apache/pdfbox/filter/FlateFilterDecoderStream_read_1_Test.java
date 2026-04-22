package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FlateFilterDecoderStream_read_1_Test {

    @Test
    public void happyPathTest() throws IOException {
        FlateFilterDecoderStream instance = new FlateFilterDecoderStream((InputStream) null);
        byte[] data = new byte[10];
        int offset = 0;
        int length = 10;
        int bytesRead = instance.read(data, offset, length);
        Assertions.assertEquals(10, bytesRead);
    }

    @Test
    public void edgeCaseTest() throws IOException {
        FlateFilterDecoderStream instance = new FlateFilterDecoderStream((InputStream) null);
        byte[] data = new byte[10];
        int offset = 0;
        int length = 10; // Assume EOF is set
        int bytesRead = instance.read(data, offset, length);
        Assertions.assertEquals(-1, bytesRead);
    }

    @Test
    public void exceptionTest() throws Exception {
        FlateFilterDecoderStream instance = new FlateFilterDecoderStream((InputStream) null);
        byte[] data = new byte[10];
        int offset = 0;
        int length = 10; // Simulate an error condition
        Assertions.assertThrows(IOException.class, () -> instance.read(data, offset, length));
    }
}