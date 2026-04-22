package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.pdmodel.PDDocument; // Import PDDocument
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.doReturn;

class PDMetadata_importXMPMetadata_Test {

    @Test
    void testImportXMPMetadata() throws IOException {
        // Arrange
        byte[] xmpData = "<xmp>Sample XMP Data</xmp>".getBytes();
        PDDocument mockDocument = Mockito.mock(PDDocument.class); // Create a mock PDDocument
        PDMetadata pdMetadata = Mockito.spy(new PDMetadata(mockDocument)); // Pass the mock to the constructor

        // Mock the createOutputStream method to return a ByteArrayOutputStream
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        doReturn(outputStream).when(pdMetadata).createOutputStream();

        // Act
        pdMetadata.importXMPMetadata(xmpData);

        // Assert
        byte[] writtenData = outputStream.toByteArray();
        assertArrayEquals(xmpData, writtenData, "The XMP data written to the output stream should match the input data.");
    }
}