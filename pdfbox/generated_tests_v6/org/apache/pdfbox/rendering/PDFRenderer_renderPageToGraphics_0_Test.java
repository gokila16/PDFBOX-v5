package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFRenderer_renderPageToGraphics_0_Test {

    @Test
    public void renderPageToGraphics_happyPath() throws IOException {
        PDDocument document = PDDocument.load(new File("path/to/your/test.pdf")); // Load a valid PDF document
        PDFRenderer instance = new PDFRenderer(document);
        Graphics2D graphics = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        int pageIndex = 0;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY);
        Assertions.assertNotNull(graphics); // Check that graphics is not null after rendering
        document.close(); // Close the document after use
    }

    @Test
    public void renderPageToGraphics_invalidPageIndex() throws Exception {
        PDDocument document = PDDocument.load(new File("path/to/your/test.pdf")); // Load a valid PDF document
        PDFRenderer instance = new PDFRenderer(document);
        Graphics2D graphics = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        int pageIndex = -1; // Invalid page index
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        Assertions.assertThrows(IOException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY));
        document.close(); // Close the document after use
    }

    @Test
    public void renderPageToGraphics_zeroScale() throws IOException {
        PDDocument document = PDDocument.load(new File("path/to/your/test.pdf")); // Load a valid PDF document
        PDFRenderer instance = new PDFRenderer(document);
        Graphics2D graphics = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        int pageIndex = 0;
        float scaleX = 0.0f; // Zero scale
        float scaleY = 0.0f; // Zero scale
        instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY);
        Assertions.assertNotNull(graphics); // Check that graphics is not null after rendering
        document.close(); // Close the document after use
    }
}