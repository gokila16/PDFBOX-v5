package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Point;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ShadedTriangle_contains_Test {

    private final ShadedTriangle receiver = new ShadedTriangle(new Point2D[] {
        new Point2D.Double(0.0, 0.0), 
        new Point2D.Double(1.0, 0.0), 
        new Point2D.Double(0.0, 1.0)
    }, new float[][] {});

    @Test
    void testContainsPointInsideTriangle() throws Exception {
        Point2D p = new Point2D.Double(0.5, 0.5); // Assuming this point is inside the triangle
        boolean result = receiver.contains(p);
        assertTrue(result, "Point should be contained in the triangle");
    }

    @Test
    void testContainsPointOnEdgeOfTriangle() throws Exception {
        Point2D p = new Point2D.Double(0.5, 0.0); // Assuming this point is on the edge of the triangle
        boolean result = receiver.contains(p);
        assertTrue(result, "Point on the edge should be contained in the triangle");
    }

    @Test
    void testContainsPointOutsideTriangle() throws Exception {
        Point2D p = new Point2D.Double(-1.0, -1.0); // Assuming this point is outside the triangle
        boolean result = receiver.contains(p);
        assertFalse(result, "Point should not be contained in the triangle");
    }
}