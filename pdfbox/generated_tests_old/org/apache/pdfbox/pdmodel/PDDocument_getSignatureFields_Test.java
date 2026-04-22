package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDDocument_getSignatureFields_Test {

    @Test
    public void testGetSignatureFields_WithoutSignatureFields() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        PDAcroForm mockAcroForm = Mockito.mock(PDAcroForm.class);
        
        // Set up the mock behavior
        Mockito.when(mockDocument.getDocumentCatalog().getAcroForm(null)).thenReturn(mockAcroForm);
        Mockito.when(mockAcroForm.getFieldTree()).thenReturn(new ArrayList<>()); // No fields
        
        // Act
        List<PDSignatureField> signatureFields = mockDocument.getSignatureFields();
        
        // Assert
        assertEquals(0, signatureFields.size(), "Expected no signature fields to be retrieved.");
    }

    @Test
    public void testGetSignatureFields_NoAcroForm() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        
        // Set up the mock behavior
        Mockito.when(mockDocument.getDocumentCatalog().getAcroForm(null)).thenReturn(null); // No AcroForm
        
        // Act
        List<PDSignatureField> signatureFields = mockDocument.getSignatureFields();
        
        // Assert
        assertEquals(0, signatureFields.size(), "Expected no signature fields to be retrieved when AcroForm is null.");
    }
}