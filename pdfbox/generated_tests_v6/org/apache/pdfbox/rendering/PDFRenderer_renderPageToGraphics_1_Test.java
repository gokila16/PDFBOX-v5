package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDFRenderer_renderPageToGraphics_1_Test {

    @Test
    void renderPageToGraphics_happyPath() throws IOException {
        PDFRenderer instance = new PDFRenderer((PDDocument) null);
        Graphics2D graphics = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        int pageIndex = 0;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        PDRectangle destination = new PDRectangle(); // Adjusted to create a new PDRectangle

        instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination);

        Assertions.assertNotNull(graphics);
        Assertions.assertTrue(graphics.getClipBounds().getWidth() > 0);
    }

    @Test
    void renderPageToGraphics_invalidPageIndex() throws Exception {
        PDFRenderer instance = new PDFRenderer((PDDocument) null);
        Graphics2D graphics = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        int pageIndex = -1; // Invalid page index
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        PDRectangle destination = new PDRectangle(); // Adjusted to create a new PDRectangle

        Assertions.assertThrows(IOException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination));
    }

    @Test
    void renderPageToGraphics_nullGraphics() throws Exception {
        PDFRenderer instance = new PDFRenderer((PDDocument) null);
        int pageIndex = 0;
        float scaleX = 1.0f;
        float scaleY = 1.0f;
        PDRectangle destination = new PDRectangle(); // Adjusted to create a new PDRectangle

        Assertions.assertThrows(NullPointerException.class, () -> instance.renderPageToGraphics(pageIndex, null, scaleX, scaleY, destination));
    }
}