package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ASCII85OutputStream_close_Test {

    private ASCII85OutputStream ascii85OutputStream;
    private ByteArrayOutputStream byteArrayOutputStream;

    @BeforeEach
    void setUp() {
        byteArrayOutputStream = new ByteArrayOutputStream();
        ascii85OutputStream = new ASCII85OutputStream(byteArrayOutputStream);
    }

    @Test
    void testCloseResetsInternalState() throws IOException {
        // Close the ASCII85OutputStream
        ascii85OutputStream.close();

        // Verify that the internal state is reset
        // Attempting to write after close should throw IOException
        assertThrows(IOException.class, () -> {
            ascii85OutputStream.write(1); // This should throw IOException
        });
    }

    @Test
    void testCloseFlushesData() throws IOException {
        // Write some data to the stream
        ascii85OutputStream.write(1);
        ascii85OutputStream.write(2);
        ascii85OutputStream.write(3);

        // Close the stream
        ascii85OutputStream.close();

        // Verify that the data has been flushed to the underlying stream
        byte[] outputData = byteArrayOutputStream.toByteArray();
        // Check that the outputData is not empty, indicating that data was flushed
        assert outputData.length > 0;
    }
}