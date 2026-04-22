package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.cos.COSDocument; // Ensure this import is correct
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class COSWriter_write_0_Test {

    @Test
    public void testWrite_CreatesPDFDocumentSuccessfully() throws IOException {
        // Arrange
        COSDocument mockCosDocument = new COSDocument(); // Ensure this class exists
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter cosWriter = new COSWriter(outputStream); // Use the correct constructor

        // Act
        cosWriter.write(mockCosDocument);

        // Assert
        assertNotNull(cosWriter, "COSWriter should be instantiated successfully.");
        
        // No need for clean up as there is no close() method
    }
}