package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ASCII85InputStream_close_Test {

    private ASCII85InputStream ascii85InputStream;

    @BeforeEach
    void setUp() {
        // Initialize the ASCII85InputStream with a sample input stream
        InputStream inputStream = new ByteArrayInputStream("sample data".getBytes());
        ascii85InputStream = new ASCII85InputStream(inputStream);
    }

    @Test
    void testCloseReleasesResources() throws IOException {
        // Close the ASCII85InputStream
        ascii85InputStream.close();

        // Verify that the stream is closed and resources are released
        // We expect an IOException when trying to read from a closed stream
        assertThrows(IOException.class, () -> {
            ascii85InputStream.read();
        }, "Expected IOException when reading from closed stream");
    }
}