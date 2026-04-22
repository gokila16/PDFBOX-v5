package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.geom.Point2D;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

class PageDrawer_appendRectangle_Test {

    @Test
    void appendRectangle_validPoints_executesSuccessfully() throws IOException {
        // Setup:
        // The PageDrawer constructor requires a non-null PageDrawerParameters object.
        // PageDrawerParameters, in turn, requires a PDPage and a Graphics2D object.
        // A PDPage should ideally be associated with a PDDocument for full functionality.
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page); // Associate page with document
            // Create a minimal BufferedImage to obtain a Graphics2D context
            BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = image.createGraphics();
            PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
            PageDrawer instance = new PageDrawer(parameters);

            Point2D p0 = new Point2D.Double(0.0, 0.0);
            Point2D p1 = new Point2D.Double(10.0, 0.0);
            Point2D p2 = new Point2D.Double(10.0, 10.0);
            Point2D p3 = new Point2D.Double(0.0, 10.0);

            // Assertions:
            Assertions.assertDoesNotThrow(() -> instance.appendRectangle(p0, p1, p2, p3));
            graphics.dispose(); // Release graphics resources
        }
    }

    @Test
    void appendRectangle_nullP0_throwsNullPointerException() throws IOException {
        // Setup:
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = image.createGraphics();
            PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
            PageDrawer instance = new PageDrawer(parameters);

            Point2D p0 = null;
            Point2D p1 = new Point2D.Double(10.0, 0.0);
            Point2D p2 = new Point2D.Double(10.0, 10.0);
            Point2D p3 = new Point2D.Double(0.0, 10.0);

            // Assertions:
            Assertions.assertThrows(NullPointerException.class, () -> instance.appendRectangle(p0, p1, p2, p3));
            graphics.dispose();
        }
    }

    @Test
    void appendRectangle_nullP1_throwsNullPointerException() throws IOException {
        // Setup:
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = image.createGraphics();
            PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
            PageDrawer instance = new PageDrawer(parameters);

            Point2D p0 = new Point2D.Double(0.0, 0.0);
            Point2D p1 = null;
            Point2D p2 = new Point2D.Double(10.0, 10.0);
            Point2D p3 = new Point2D.Double(0.0, 10.0);

            // Assertions:
            Assertions.assertThrows(NullPointerException.class, () -> instance.appendRectangle(p0, p1, p2, p3));
            graphics.dispose();
        }
    }

    @Test
    void appendRectangle_nullP2_throwsNullPointerException() throws IOException {
        // Setup:
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = image.createGraphics();
            PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
            PageDrawer instance = new PageDrawer(parameters);

            Point2D p0 = new Point2D.Double(0.0, 0.0);
            Point2D p1 = new Point2D.Double(10.0, 0.0);
            Point2D p2 = null;
            Point2D p3 = new Point2D.Double(0.0, 10.0);

            // Assertions:
            Assertions.assertThrows(NullPointerException.class, () -> instance.appendRectangle(p0, p1, p2, p3));
            graphics.dispose();
        }
    }

    @Test
    void appendRectangle_nullP3_throwsNullPointerException() throws IOException {
        // Setup:
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = image.createGraphics();
            PageDrawerParameters parameters = new PageDrawerParameters(page, graphics);
            PageDrawer instance = new PageDrawer(parameters);

            Point2D p0 = new Point2D.Double(0.0, 0.0);
            Point2D p1 = new Point2D.Double(10.0, 0.0);
            Point2D p2 = new Point2D.Double(10.0, 10.0);
            Point2D p3 = null;

            // Assertions:
            Assertions.assertThrows(NullPointerException.class, () -> instance.appendRectangle(p0, p1, p2, p3));
            graphics.dispose();
        }
    }
}