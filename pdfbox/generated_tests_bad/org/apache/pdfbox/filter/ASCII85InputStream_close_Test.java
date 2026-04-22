package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.filter.ASCII85InputStream; // Added import for the class under test

public class ASCII85InputStream_close_Test {

    // Assuming ASCII85InputStream is available in the org.apache.pdfbox.filter package
    // and has a constructor ASCII85InputStream(InputStream)
    // and a public void close() throws IOException method.

    @Test
    void closeSuccessfully() throws Exception {
        // Setup
        InputStream _is_instance = new java.io.ByteArrayInputStream(new byte[0]);
        ASCII85InputStream instance = new ASCII85InputStream(_is_instance);

        // Method calls and Assertions
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> instance.close());
    }
}