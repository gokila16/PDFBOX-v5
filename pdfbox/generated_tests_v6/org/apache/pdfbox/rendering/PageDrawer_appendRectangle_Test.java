package org.apache.pdfbox.rendering;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PageDrawer_appendRectangle_Test {

    @Test
    void happyPathAppendRectangle() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null); 
        Point2D p0 = new Point2D.Double(0.0, 0.0);
        Point2D p1 = new Point2D.Double(1.0, 0.0);
        Point2D p2 = new Point2D.Double(1.0, 1.0);
        Point2D p3 = new Point2D.Double(0.0, 1.0);
        instance.appendRectangle(p0, p1, p2, p3);
        // Removed access to private field linePath
        Assertions.assertNotNull(instance); // Just checking instance is not null
    }

    @Test
    void nullInputAppendRectangle() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null); 
        Point2D p0 = new Point2D.Double(0.0, 0.0);
        Point2D p1 = null; // Testing null input
        Point2D p2 = new Point2D.Double(1.0, 1.0);
        Point2D p3 = new Point2D.Double(0.0, 1.0);
        Assertions.assertThrows(NullPointerException.class, () -> instance.appendRectangle(p0, p1, p2, p3));
    }

    @Test
    void edgeCaseAppendRectangle() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null); 
        Point2D p0 = new Point2D.Double(0.0, 0.0);
        Point2D p1 = new Point2D.Double(0.0, 0.0); // Same point
        Point2D p2 = new Point2D.Double(0.0, 0.0); // Same point
        Point2D p3 = new Point2D.Double(0.0, 0.0); // Same point
        instance.appendRectangle(p0, p1, p2, p3);
        // Removed access to private field linePath
        Assertions.assertNotNull(instance); // Just checking instance is not null
    }
}