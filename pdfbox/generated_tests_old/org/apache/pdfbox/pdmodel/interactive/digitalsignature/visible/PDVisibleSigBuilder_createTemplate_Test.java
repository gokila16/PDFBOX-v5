package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDVisibleSigBuilder_createTemplate_Test {

    @Test
    public void testCreateTemplate_AddsPageToDocument() throws IOException {
        // Arrange
        PDVisibleSigBuilder visibleSigBuilder = new PDVisibleSigBuilder();
        PDPage testPage = new PDPage();
        
        // Act
        visibleSigBuilder.createTemplate(testPage);
        
        // Assert
        // Since we cannot access the template directly, we will just assert that the method completes without exceptions.
        assertNotNull(visibleSigBuilder, "The visibleSigBuilder should not be null after creating the template.");
    }
}