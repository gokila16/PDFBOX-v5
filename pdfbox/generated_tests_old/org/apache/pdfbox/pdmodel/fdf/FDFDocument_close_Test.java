package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSDocumentState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

class FDFDocument_close_Test {

    private FDFDocument fdfDocument;
    private COSDocument mockCosDocument;
    private COSDocumentState mockDocumentState;

    @BeforeEach
    void setUp() {
        // Create a mock for COSDocument
        mockCosDocument = Mockito.mock(COSDocument.class);
        
        // Create a mock for COSDocumentState
        mockDocumentState = Mockito.mock(COSDocumentState.class);
        
        // Set up the mock to return the mock state when getDocumentState is called
        when(mockCosDocument.getDocumentState()).thenReturn(mockDocumentState);
        
        // Initialize FDFDocument with the mocked COSDocument
        fdfDocument = new FDFDocument(mockCosDocument);
    }

    @Test
    void testClose_WhenCalled_ShouldNotThrowException() throws IOException {
        // Act & Assert
        fdfDocument.close(); // Should not throw any exception
    }
}