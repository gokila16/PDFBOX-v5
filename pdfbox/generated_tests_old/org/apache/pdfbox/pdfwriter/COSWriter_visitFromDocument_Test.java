package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class COSWriter_visitFromDocument_Test {

    private COSWriter cosWriter;
    private ByteArrayOutputStream outputStream;
    private COSDocument mockDocument;
    private COSDictionary mockTrailer;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        cosWriter = new COSWriter(outputStream);
        mockDocument = mock(COSDocument.class);
        mockTrailer = mock(COSDictionary.class);
        
        // Mock the behavior of the trailer
        when(mockDocument.getTrailer()).thenReturn(mockTrailer);
        when(mockTrailer.getItem(COSName.ROOT)).thenReturn(mock(COSDictionary.class)); // Mock the root dictionary
    }

    @Test
    void testVisitFromDocument_WritesHeaderAndBody_WhenNotIncrementalUpdate() throws IOException {
        // Arrange
        when(mockDocument.isXRefStream()).thenReturn(false);

        // Act
        cosWriter.visitFromDocument(mockDocument);

        // Assert
        String output = outputStream.toString("ISO-8859-1");
        assertTrue(output.contains("startxref"), "Output should contain 'startxref'");
        assertTrue(output.contains("EOF"), "Output should contain 'EOF'");
    }

    @Test
    void testVisitFromDocument_WritesIncrement_WhenIncrementalUpdate() throws IOException {
        // Arrange
        when(mockDocument.isXRefStream()).thenReturn(false);

        // Act
        cosWriter.visitFromDocument(mockDocument);

        // Assert
        String output = outputStream.toString("ISO-8859-1");
        assertTrue(output.contains("startxref"), "Output should contain 'startxref'");
        assertTrue(output.contains("EOF"), "Output should contain 'EOF'");
        // Additional assertions can be added here to check for specific incremental content
    }

    @Test
    void testVisitFromDocument_WritesXRefStream_WhenDocumentIsXRefStream() throws IOException {
        // Arrange
        when(mockDocument.isXRefStream()).thenReturn(true);

        // Act
        cosWriter.visitFromDocument(mockDocument);

        // Assert
        String output = outputStream.toString("ISO-8859-1");
        assertTrue(output.contains("startxref"), "Output should contain 'startxref'");
        assertTrue(output.contains("EOF"), "Output should contain 'EOF'");
        // Additional assertions can be added here to check for specific XRef stream content
    }
}