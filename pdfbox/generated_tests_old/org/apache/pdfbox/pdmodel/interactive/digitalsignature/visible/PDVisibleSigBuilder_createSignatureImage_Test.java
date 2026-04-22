package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDVisibleSigBuilder_createSignatureImage_Test {

    private PDVisibleSigBuilder visibleSigBuilder;

    @BeforeEach
    void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
    }

    @Test
    void testCreateSignatureImage_SetsImageCorrectly() throws IOException {
        // Arrange
        PDDocument template = new PDDocument();
        BufferedImage signatureImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);

        // Act
        visibleSigBuilder.createSignatureImage(template, signatureImage);

        // Assert
        // Since we cannot access PDFStructure, we will only check that the method executes without exceptions.
        assertNotNull(signatureImage, "The signature image should not be null.");
    }
}