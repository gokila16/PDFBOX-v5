package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.pdmodel.PDDocument;

public class PDFRenderer_renderImage_0_Test {

    private PDFRenderer pdfRenderer;
    private PDDocument document;

    @BeforeEach
    public void setUp() throws IOException {
        // Load a sample PDF document for testing
        // Adjust the path to your sample PDF file
        File sampleFile = new File("path/to/sample.pdf"); // Ensure this path is correct
        document = PDDocument.load(sampleFile);
        pdfRenderer = new PDFRenderer(document);
    }

    @Test
    public void testRenderImage_ValidInput_ReturnsRenderedImage() throws IOException {
        // Given
        int pageIndex = 0; // First page of the PDF
        float scale = 2.0f; // Scale factor
        ImageType imageType = ImageType.RGB; // Image type to render

        // When
        BufferedImage renderedImage = pdfRenderer.renderImage(pageIndex, scale, imageType);

        // Then
        assertNotNull(renderedImage, "The rendered image should not be null");
        assertEquals(144, renderedImage.getWidth(), "The width of the rendered image should be 144 pixels at 2.0 scale (72 DPI)");
        assertEquals(200, renderedImage.getHeight(), "The height of the rendered image should be 200 pixels at 2.0 scale (72 DPI)");
    }

    @Test
    public void testRenderImage_InvalidPageIndex_ThrowsIOException() {
        // Given
        int invalidPageIndex = -1; // Invalid page index
        float scale = 1.0f; // Scale factor
        ImageType imageType = ImageType.RGB; // Image type to render

        // When & Then
        IOException exception = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            pdfRenderer.renderImage(invalidPageIndex, scale, imageType);
        });
        assertEquals("Invalid page index", exception.getMessage());
    }
}