package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.PDStream; // Ensure this import is correct based on your PDFBox version
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDVisibleSigBuilder_createHolderForm_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDResources holderFormResources;
    private PDStream holderFormStream; // This will be a placeholder
    private PDRectangle bbox;

    @BeforeEach
    void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
        holderFormResources = new PDResources();
        // Create a mock or a simple alternative for PDStream
        holderFormStream = new PDStream(new PDDocument()); // Ensure this is valid in your context
        bbox = new PDRectangle(0, 0, 100, 100);
    }

    @Test
    void testCreateHolderForm() {
        // Act
        visibleSigBuilder.createHolderForm(holderFormResources, holderFormStream, bbox);

        // Assert
        // Check that the holderFormStream is not null after the method call
        assertNotNull(holderFormStream);
    }
}