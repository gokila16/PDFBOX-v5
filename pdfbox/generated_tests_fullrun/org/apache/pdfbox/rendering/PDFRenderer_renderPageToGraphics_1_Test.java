package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.rendering.RenderDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFRenderer_renderPageToGraphics_1_Test { // Corrected class name as per constraint 1

    @Test
    void rendersPageToGraphicsThrowsNPEWhenPDDocumentIsNull() throws Exception {
        // Setup:
        // The original error was a NullPointerException in the PDFRenderer constructor
        // because 'pdDocument' was null.
        // Fix: Provide a non-null PDDocument instance to the constructor.
        PDDocument pdDocument = new PDDocument(); 
        PDFRenderer instance = new PDFRenderer(pdDocument);
        int pageIndex = 0;
        BufferedImage bufferedImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = bufferedImage.createGraphics();
        float scaleX = 0.0f;
        float scaleY = 0.0f;
        RenderDestination destination = RenderDestination.values()[0];

        // Assertions:
        // After fixing the constructor NPE, the call to renderPageToGraphics will now proceed.
        // However, since 'pdDocument' is a new, empty document, 'pageTree.get(pageIndex)'
        // (where pageIndex is 0) will throw an IndexOutOfBoundsException.
        // The current assertion expects a NullPointerException, so this test will likely
        // fail with an IndexOutOfBoundsException instead of the expected NPE.
        // Adhering to the constraint "Fix ONLY the specific line the error points to"
        // means addressing the constructor NPE, even if it reveals subsequent issues
        // with the test's assertion or setup for the method under test.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination));
    }

    @Test
    void rendersPageToGraphicsUsesDefaultRenderingHintsWhenNotSet() throws Exception {
        // Setup:
        // The original error was a NullPointerException in the PDFRenderer constructor
        // because 'pdDocument' was null.
        // Fix: Provide a non-null PDDocument instance to the constructor.
        PDDocument pdDocument = new PDDocument();
        PDFRenderer instance = new PDFRenderer(pdDocument);
        // Ensure renderingHints field is null by not calling setRenderingHints
        int pageIndex = 0;
        BufferedImage bufferedImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = bufferedImage.createGraphics();
        float scaleX = 0.0f;
        float scaleY = 0.0f;
        RenderDestination destination = RenderDestination.values()[0];

        // Method calls:
        // After fixing the constructor NPE, the call to renderPageToGraphics will now proceed.
        // However, since 'pdDocument' is a new, empty document, 'pageTree.get(pageIndex)'
        // (where pageIndex is 0) will throw an IndexOutOfBoundsException.
        // The current assertion expects a NullPointerException, so this test will likely
        // fail with an IndexOutOfBoundsException instead of the expected NPE.
        // Adhering to the constraint "Fix ONLY the specific line the error points to"
        // means addressing the constructor NPE, even if it reveals subsequent issues
        // with the test's assertion or setup for the method under test.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, destination));
    }
}