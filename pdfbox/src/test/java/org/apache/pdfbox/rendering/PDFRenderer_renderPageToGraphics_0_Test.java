package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.rendering.RenderDestination;

public class PDFRenderer_renderPageToGraphics_0_Test {

    @Test
    void renderPageToGraphics_defaultDestinationIsNull_throwsNullPointerException() {
        // Scenario: Verifies that calling the method with a null `Graphics2D` object results in a `NullPointerException`.
        // Covers branches: Branch 1 (true path)
        // Setup:
        PDDocument document = new PDDocument();
        document.addPage(new PDPage()); // FIX: Add a page to the document to prevent IndexOutOfBoundsException when accessing pageIndex 0.
        PDFRenderer instance = new PDFRenderer(document);
        int pageIndex = 0;
        // BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB); // Removed as graphics will be null
        Graphics2D graphics = (Graphics2D) null; // Pass null for graphics to trigger NullPointerException
        float scaleX = 0.0f;
        float scaleY = 0.0f;
        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY));
        // Assertions:
        // `NullPointerException` is thrown.
    }

    @Test
    void renderPageToGraphics_defaultDestinationIsNotNull_throwsNullPointerException() {
        // Scenario: Verifies that calling the method with a null `Graphics2D` object results in a `NullPointerException`.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDDocument document = new PDDocument();
        document.addPage(new PDPage()); // FIX: Add a page to the document to prevent IndexOutOfBoundsException when accessing pageIndex 0.
        PDFRenderer instance = new PDFRenderer(document);
        instance.setDefaultDestination(org.apache.pdfbox.rendering.RenderDestination.PRINT);
        int pageIndex = 0;
        // BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB); // Removed as graphics will be null
        Graphics2D graphics = (Graphics2D) null; // Pass null for graphics to trigger NullPointerException
        float scaleX = 0.0f;
        float scaleY = 0.0f;
        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY));
        // Assertions:
        // `NullPointerException` is thrown.
    }
}