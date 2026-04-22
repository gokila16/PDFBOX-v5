package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignatureField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDVisibleSigBuilder_createSignatureRectangle_Test {

    private PDVisibleSigBuilder visibleSigBuilder;

    @BeforeEach
    public void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
    }

    @Test
    public void testCreateSignatureRectangle() throws IOException {
        // Arrange
        PDDocument document = new PDDocument(); // Create a new PDDocument
        PDSignatureField signatureField = new PDSignatureField(document.getDocumentCatalog()); // Create a PDSignatureField with a valid parent
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(document, new ByteArrayInputStream(new byte[0]), 0); // Create a PDVisibleSignDesigner with a valid document and input stream

        // Act
        visibleSigBuilder.createSignatureRectangle(signatureField, properties);

        // Assert
        assertNotNull(signatureField.getWidgets(), "Widgets should not be null after creating signature rectangle");
        
        // Clean up
        document.close(); // Close the document to avoid memory leaks
    }
}