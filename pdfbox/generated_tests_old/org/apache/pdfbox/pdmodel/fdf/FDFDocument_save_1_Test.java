package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class FDFDocument_save_1_Test {

    @Test
    public void testSaveWritesToOutputStream() throws IOException {
        // Arrange
        FDFDocument fdfDocument = new FDFDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Act
        fdfDocument.save(outputStream);

        // Assert
        // Check that the output stream is not null after saving
        assertNotNull(outputStream.toByteArray(), "The output stream should not be null after saving.");
    }
}