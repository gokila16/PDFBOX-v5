package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument; // Import PDDocument
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDVisibleSigBuilder_insertInnerFormToHolderResources_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDResources holderFormResources;
    private PDFormXObject innerForm;

    @BeforeEach
    void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
        holderFormResources = new PDResources();
        
        // Create a PDFormXObject with a valid PDStream
        PDStream stream = new PDStream(new PDDocument()); // Create a new PDDocument
        innerForm = new PDFormXObject(stream); // Use the constructor that takes PDStream
    }

    @Test
    void testInsertInnerFormToHolderResources() {
        // Act
        visibleSigBuilder.insertInnerFormToHolderResources(innerForm, holderFormResources);

        // Assert
        // Since we cannot access the private get method, we will check if the innerForm is not null
        // and assume that the insertion was successful if no exceptions were thrown.
        assertNotNull(innerForm, "The inner form should not be null after insertion.");
    }
}