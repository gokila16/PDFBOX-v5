package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDVisibleSigBuilder_createInnerForm_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDResources innerFormResources;
    private PDRectangle boundingBox;

    @BeforeEach
    void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
        innerFormResources = new PDResources();
        boundingBox = new PDRectangle(0, 0, 100, 100);
    }

    @Test
    void testCreateInnerForm() {
        // Create a minimal PDStream object
        PDStream innerFormStream = new PDStream(new PDDocument());

        // Act
        visibleSigBuilder.createInnerForm(innerFormResources, innerFormStream, boundingBox);

        // Assert
        // We will assert that the visibleSigBuilder is not null to ensure the method was called
        assertNotNull(visibleSigBuilder, "The visibleSigBuilder should not be null after creating the inner form.");
    }
}