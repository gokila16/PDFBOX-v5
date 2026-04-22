package org.apache.pdfbox.rendering;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFRenderer_renderImage_1_Test {

    @Test
    public void renderImage_happyPath() throws IOException {
        PDDocument document = PDDocument.load((File) null); // Load a valid document here
        PDFRenderer instance = new PDFRenderer(document);
        int pageIndex = 0;
        float scale = 1.0f;
        ImageType imageType = ImageType.values()[0];
        RenderDestination destination = RenderDestination.values()[0];
        BufferedImage image = instance.renderImage(pageIndex, scale, imageType, destination);
        Assertions.assertNotNull(image);
    }

    @Test
    public void renderImage_maxSizeExceeded() throws Exception {
        PDDocument document = PDDocument.load((File) null); // Load a valid document here
        PDFRenderer instance = new PDFRenderer(document);
        int pageIndex = 0;
        float scale = 10000.0f;
        ImageType imageType = ImageType.values()[0];
        RenderDestination destination = RenderDestination.values()[0];
        Assertions.assertThrows(IOException.class, () -> instance.renderImage(pageIndex, scale, imageType, destination));
    }

    @Test
    public void renderImage_invalidPageIndex() throws Exception {
        PDDocument document = PDDocument.load((File) null); // Load a valid document here
        PDFRenderer instance = new PDFRenderer(document);
        int pageIndex = -1;
        float scale = 1.0f;
        ImageType imageType = ImageType.values()[0];
        RenderDestination destination = RenderDestination.values()[0];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.renderImage(pageIndex, scale, imageType, destination));
    }
}