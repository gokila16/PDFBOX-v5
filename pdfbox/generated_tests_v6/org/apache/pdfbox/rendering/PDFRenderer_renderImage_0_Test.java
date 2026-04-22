package org.apache.pdfbox.rendering;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFRenderer_renderImage_0_Test {

    @Test
    public void renderImage_happyPath() throws IOException, URISyntaxException {
        PDDocument document = PDDocument.load(getClass().getResourceAsStream("/path/to/your/test.pdf")); // Load a valid PDF document
        PDFRenderer instance = new PDFRenderer(document);
        int pageIndex = 0;
        float scale = 1.0f;
        org.apache.pdfbox.rendering.ImageType imageType = org.apache.pdfbox.rendering.ImageType.values()[0];
        BufferedImage image = instance.renderImage(pageIndex, scale, imageType);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(72, image.getWidth());
        Assertions.assertEquals(72, image.getHeight());
        document.close(); // Close the document after use
    }

    @Test
    public void renderImage_invalidPageIndex() throws Exception {
        PDDocument document = PDDocument.load(getClass().getResourceAsStream("/path/to/your/test.pdf")); // Load a valid PDF document
        PDFRenderer instance = new PDFRenderer(document);
        int pageIndex = -1; // Invalid page index
        float scale = 1.0f;
        org.apache.pdfbox.rendering.ImageType imageType = org.apache.pdfbox.rendering.ImageType.values()[0];
        Assertions.assertThrows(IOException.class, () -> instance.renderImage(pageIndex, scale, imageType));
        document.close(); // Close the document after use
    }

    @Test
    public void renderImage_zeroScale() throws Exception {
        PDDocument document = PDDocument.load(getClass().getResourceAsStream("/path/to/your/test.pdf")); // Load a valid PDF document
        PDFRenderer instance = new PDFRenderer(document);
        int pageIndex = 0;
        float scale = 0.0f; // Zero scale
        org.apache.pdfbox.rendering.ImageType imageType = org.apache.pdfbox.rendering.ImageType.values()[0];
        Assertions.assertThrows(IOException.class, () -> instance.renderImage(pageIndex, scale, imageType));
        document.close(); // Close the document after use
    }
}