package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.apache.pdfbox.pdmodel.PDDocument;

import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDFRenderer_renderImage_1_Test {

    @Test
    void testRenderImage_validInput_returnsRenderedImage() throws IOException {
        // Arrange
        PDDocument document = Mockito.mock(PDDocument.class); // Mock PDDocument
        PDFRenderer pdfRenderer = new PDFRenderer(document); // Pass the mock to the constructor
        int pageIndex = 0;
        float scale = 1.0f;
        ImageType imageType = ImageType.ARGB; // Use the enum value directly
        RenderDestination destination = RenderDestination.DEFAULT; // Use a predefined enum value

        // Mock the behavior of the PDFRenderer's renderImage method
        BufferedImage expectedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Mockito.when(pdfRenderer.renderImage(pageIndex, scale, imageType, destination)).thenReturn(expectedImage);

        // Act
        BufferedImage actualImage = pdfRenderer.renderImage(pageIndex, scale, imageType, destination);

        // Assert
        assertNotNull(actualImage, "The rendered image should not be null");
        assertEquals(expectedImage.getWidth(), actualImage.getWidth(), "The width of the rendered image should match the expected width");
        assertEquals(expectedImage.getHeight(), actualImage.getHeight(), "The height of the rendered image should match the expected height");
    }

    @Test
    void testRenderImage_pageIndexOutOfBounds_throwsIOException() {
        // Arrange
        PDDocument document = Mockito.mock(PDDocument.class); // Mock PDDocument
        PDFRenderer pdfRenderer = new PDFRenderer(document); // Pass the mock to the constructor
        int invalidPageIndex = -1; // Invalid page index
        float scale = 1.0f;
        ImageType imageType = ImageType.ARGB; // Use the enum value directly
        RenderDestination destination = RenderDestination.DEFAULT; // Use a predefined enum value

        // Act & Assert
        assertThrows(IOException.class, () -> {
            pdfRenderer.renderImage(invalidPageIndex, scale, imageType, destination);
        }, "Expected IOException for invalid page index");
    }

    @Test
    void testRenderImage_largeImageSize_throwsIOException() {
        // Arrange
        PDDocument document = Mockito.mock(PDDocument.class); // Mock PDDocument
        PDFRenderer pdfRenderer = new PDFRenderer(document); // Pass the mock to the constructor
        int pageIndex = 0;
        float scale = 10000.0f; // Large scale to exceed maximum size
        ImageType imageType = ImageType.ARGB; // Use the enum value directly
        RenderDestination destination = RenderDestination.DEFAULT; // Use a predefined enum value

        // Act & Assert
        assertThrows(IOException.class, () -> {
            pdfRenderer.renderImage(pageIndex, scale, imageType, destination);
        }, "Expected IOException for exceeding maximum image size");
    }
}