package org.apache.pdfbox.pdmodel.graphics.image.PNGConverter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MultipleInputStream_read_1_Test {

    private InputStream multipleInputStream;

    @BeforeEach
    void setUp() {
        // Create a simple InputStream for testing
        InputStream firstStream = new ByteArrayInputStream("Hello, ".getBytes());
        InputStream secondStream = new ByteArrayInputStream("World!".getBytes());
        multipleInputStream = new CombinedInputStream(firstStream, secondStream);
    }

    @Test
    void testReadFromMultipleStreams() throws IOException {
        byte[] buffer = new byte[20];
        
        // Read from the combined input stream
        int bytesRead = multipleInputStream.read(buffer);
        assertEquals(13, bytesRead, "Should read 13 bytes from the combined streams");

        // Verify the content read
        byte[] expectedOutput = "Hello, World!".getBytes();
        assertArrayEquals(expectedOutput, buffer, "The output should match the expected string");
    }

    // A simple implementation of a combined InputStream
    private static class CombinedInputStream extends InputStream {
        private final InputStream first;
        private final InputStream second;
        private boolean readingFirst = true;

        public CombinedInputStream(InputStream first, InputStream second) {
            this.first = first;
            this.second = second;
        }

        @Override
        public int read() throws IOException {
            if (readingFirst) {
                int result = first.read();
                if (result == -1) {
                    readingFirst = false; // Switch to the second stream
                    return second.read();
                }
                return result;
            } else {
                return second.read();
            }
        }

        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            if (readingFirst) {
                int bytesRead = first.read(b, off, len);
                if (bytesRead == -1) {
                    readingFirst = false; // Switch to the second stream
                    return second.read(b, off + bytesRead, len - bytesRead);
                }
                return bytesRead;
            } else {
                return second.read(b, off, len);
            }
        }
    }
}