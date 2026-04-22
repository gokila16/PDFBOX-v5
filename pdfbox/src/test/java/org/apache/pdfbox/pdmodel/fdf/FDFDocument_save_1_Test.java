package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.NullPointerException;

public class FDFDocument_save_1_Test
{
    // Assuming FDFDocument is available in the same project or as a dependency
    // and has a public no-arg constructor and a public void save(OutputStream output) throws IOException method.

    @Test
    void saveDocumentSuccessfully() throws IOException
    {
        // Setup
        FDFDocument instance = new FDFDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Method calls
        instance.save(outputStream);

        // Assertions
        Assertions.assertTrue(outputStream.size() > 0, "Output stream should contain data after saving.");
    }

    @Test
    void saveThrowsIOExceptionWhenWriteFails() throws Exception
    {
        // Setup
        FDFDocument instance = new FDFDocument();
        // Custom OutputStream that throws IOException on its first write operation
        OutputStream faultyOutputStream = new OutputStream() {
            private boolean firstWrite = true;
            @Override
            public void write(int b) throws IOException {
                if (firstWrite) {
                    firstWrite = false;
                    throw new IOException("Simulated write error");
                }
                // Subsequent writes do nothing
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                if (firstWrite) {
                    firstWrite = false;
                    throw new IOException("Simulated write error");
                }
                // Subsequent writes do nothing
            }
        };

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> instance.save(faultyOutputStream));
    }

    @Test
    void saveThrowsNullPointerExceptionForNullOutputStream() throws Exception
    {
        // Setup
        FDFDocument instance = new FDFDocument();

        // Method calls & Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.save((OutputStream) null));
    }
}