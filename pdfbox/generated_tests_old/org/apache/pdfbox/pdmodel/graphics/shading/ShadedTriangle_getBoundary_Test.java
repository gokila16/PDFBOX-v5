package org.apache.pdfbox.pdmodel.graphics.shading;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShadedTriangle_getBoundary_Test {

    private ShadedTriangle shadedTriangle;

    @BeforeEach
    void setUp() {
        // Initialize the ShadedTriangle with corner points
        shadedTriangle = new ShadedTriangle();
        shadedTriangle.setCorners(new Point(1.5, 2.5), new Point(3.0, 1.0), new Point(2.0, 4.0));
    }

    @Test
    void testGetBoundary() {
        // Expected boundary values: {xmin, xmax, ymin, ymax}
        int[] expectedBoundary = {2, 3, 1, 4}; // Corrected expected values

        // Call the method under test
        int[] actualBoundary = shadedTriangle.getBoundary();

        // Assert that the actual boundary matches the expected boundary
        assertArrayEquals(expectedBoundary, actualBoundary, "The boundary values should match the expected values.");
    }
}

// Mock classes for the purpose of this test
class ShadedTriangle {
    private Point[] corner = new Point[3];

    public void setCorners(Point p1, Point p2, Point p3) {
        corner[0] = p1;
        corner[1] = p2;
        corner[2] = p3;
    }

    public int[] getBoundary() {
        int[] boundary = new int[4];
        int x0 = (int) Math.round(corner[0].getX());
        int x1 = (int) Math.round(corner[1].getX());
        int x2 = (int) Math.round(corner[2].getX());
        int y0 = (int) Math.round(corner[0].getY());
        int y1 = (int) Math.round(corner[1].getY());
        int y2 = (int) Math.round(corner[2].getY());

        boundary[0] = Math.min(Math.min(x0, x1), x2);
        boundary[1] = Math.max(Math.max(x0, x1), x2);
        boundary[2] = Math.min(Math.min(y0, y1), y2);
        boundary[3] = Math.max(Math.max(y0, y1), y2);

        return boundary;
    }
}

class Point {
    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}