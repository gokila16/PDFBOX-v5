package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URISyntaxException;
// org.apache.pdfbox.pdmodel.PDDocument is implicitly used by the test methods

public class PDDocument_saveIncremental_0_Test
{
    @Test
    void saveIncrementalThrowsIllegalStateExceptionWhenDocumentNotLoadedFromFile() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> document.saveIncremental(outputStream));
        
        // Clean up
        document.close();
    }

    @Test
    void saveIncrementalSuccessfullyWritesUpdate() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
        PDDocument document = PDDocument.load(pdfFile);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Method calls:
        document.saveIncremental(outputStream);

        // Assertions:
        Assertions.assertTrue(outputStream.size() > 0); // Verify that some content was written
        
        // Clean up
        document.close();
    }

    @Test
    void saveIncrementalThrowsIOExceptionWhenOutputStreamFails() throws IOException, URISyntaxException
    {
        // Setup:
        File pdfFile = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
        PDDocument document = PDDocument.load(pdfFile);
        OutputStream faultyOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Simulated write error");
            }
        };

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> document.saveIncremental(faultyOutputStream));
        
        // Clean up
        document.close();
    }
}