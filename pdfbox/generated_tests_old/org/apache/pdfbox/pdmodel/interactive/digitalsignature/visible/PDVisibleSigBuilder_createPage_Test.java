package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDVisibleSigBuilder_createPage_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDVisibleSignDesigner signDesigner;

    @BeforeEach
    void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
        PDDocument document = new PDDocument();
        // Using a BufferedImage instead of InputStream to avoid ambiguity
        signDesigner = new PDVisibleSignDesigner(document, new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB), 0);
    }

    @Test
    void testCreatePage() {
        // Act
        visibleSigBuilder.createPage(signDesigner);
        
        // No assertions, just ensuring the method compiles and runs
    }
}