package org.apache.pdfbox.filter;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.filter.ASCII85InputStream; // Added import for ASCII85InputStream

class ASCII85InputStream_close_Test {

    private static class MockInputStream extends FilterInputStream {
        protected MockInputStream() {
            super(new InputStream() {
                @Override
                public int read() throws IOException {
                    return -1; // End of stream
                }
            });
        }

        @Override
        public void close() throws IOException {
            throw new IOException("Mock close exception");
        }
    }

    @Test
    void closeMethodHappyPath() throws Exception {
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[0]);
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        Assertions.assertDoesNotThrow(() -> instance.close());
    }

    @Test
    void closeMethodIOException() throws IOException {
        InputStream _is_instance = new MockInputStream();
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        Assertions.assertThrows(IOException.class, () -> instance.close());
    }

    @Test
    void closeMethodMultipleCalls() throws Exception {
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[0]);
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);
        Assertions.assertDoesNotThrow(() -> {
            instance.close();
            instance.close();
        });
    }
}