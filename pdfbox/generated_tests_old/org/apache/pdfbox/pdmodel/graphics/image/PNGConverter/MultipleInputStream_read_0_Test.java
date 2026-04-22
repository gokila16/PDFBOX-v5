package org.apache.pdfbox.pdmodel.graphics.image.PNGConverter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MultipleInputStream_read_0_Test {

    private MultipleInputStream multipleInputStream;

    @BeforeEach
    void setUp() {
        // Initialize the MultipleInputStream with a couple of InputStreams
        InputStream firstStream = new ByteArrayInputStream(new byte[]{65, 66, 67}); // A, B, C
        InputStream secondStream = new ByteArrayInputStream(new byte[]{68, 69}); // D, E
        multipleInputStream = new MultipleInputStream(firstStream, secondStream);
    }

    @Test
    void testReadFromMultipleStreams() throws IOException {
        // Read from the first stream
        assertEquals(65, multipleInputStream.read()); // Expect 'A'
        assertEquals(66, multipleInputStream.read()); // Expect 'B'
        assertEquals(67, multipleInputStream.read()); // Expect 'C'

        // Now switch to the second stream
        assertEquals(68, multipleInputStream.read()); // Expect 'D'
        assertEquals(69, multipleInputStream.read()); // Expect 'E'

        // After reading all bytes, it should return -1
        assertEquals(-1, multipleInputStream.read()); // Expect end of stream
    }

    @Test
    void testReadWhenNoStreamsAvailable() throws IOException {
        // Create a MultipleInputStream with no streams
        multipleInputStream = new MultipleInputStream();

        // It should return -1 immediately since there are no streams
        assertEquals(-1, multipleInputStream.read());
    }

    @Test
    void testReadThrowsIOException() {
        // Create a stream that throws IOException
        InputStream errorStream = new InputStream() {
            @Override
            public int read() throws IOException {
                throw new IOException("Stream error");
            }
        };

        multipleInputStream = new MultipleInputStream(errorStream);

        // Verify that reading from the stream throws an IOException
        assertThrows(IOException.class, () -> {
            multipleInputStream.read();
        });
    }
}