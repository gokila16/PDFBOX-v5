package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ASCII85InputStream_read_0_Test {

    @Test
    void happyPathReadTest() throws IOException {
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[]{'!', 'u', 'u', 'u', 'u'});
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        int expectedByte = 'u'; // Assuming 'u' is the expected byte to read
        Assertions.assertEquals(expectedByte, instance.read(), "The byte read should match the expected byte.");
    }

    @Test
    void endOfStreamTest() throws IOException {
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[]{'!', 'u', 'u', 'u', 'u'});
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        instance.read(); // Read until the end
        Assertions.assertEquals(-1, instance.read(), "The read method should return -1 at the end of the stream.");
    }

    @Test
    void invalidDataTest() throws Exception {
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[]{'!', 'u', 'u', 'u', 'u', (byte) 255});
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        Assertions.assertThrows(IOException.class, () -> instance.read(), "An IOException should be thrown for invalid data.");
    }
}