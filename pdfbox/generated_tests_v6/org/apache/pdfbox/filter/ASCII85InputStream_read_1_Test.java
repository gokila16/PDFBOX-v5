package org.apache.pdfbox.filter;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.filter.ASCII85InputStream; // Added import for ASCII85InputStream

class ASCII85InputStream_read_1_Test { // Corrected class name

    @Test
    void happyPathReadTest() throws IOException {
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[]{1, 2, 3, 4, 5});
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        byte[] data = new byte[5];
        int offset = 0;
        int len = 5;
        int result = instance.read(data, offset, len);
        Assertions.assertEquals(5, result);
        Assertions.assertArrayEquals(new byte[]{1, 2, 3, 4, 5}, data);
    }

    @Test
    void edgeCaseReadTest() throws IOException {
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[0]);
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        byte[] data = new byte[5];
        int offset = 0;
        int len = 5;
        int result = instance.read(data, offset, len);
        Assertions.assertEquals(-1, result);
    }

    @Test
    void exceptionOnReadTest() throws IOException {
        // Setup for exception case
        InputStream _is_instance = new FilterInputStream(new InputStream() {
            @Override
            public int read() throws IOException {
                throw new IOException("Read error");
            }
        }) {
            @Override
            public int read(byte[] b, int off, int len) throws IOException {
                return super.read(b, off, len);
            }
        };
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        byte[] data = new byte[5];
        int offset = 0;
        int len = 5;
        Assertions.assertThrows(IOException.class, () -> {
            instance.read(data, offset, len);
        });
    }
}