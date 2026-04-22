package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ShadedTriangle_getBoundary_Test {

    private final Point2D[] corners;

    public ShadedTriangle_getBoundary_Test(Point2D corner0, Point2D corner1, Point2D corner2) {
        this.corners = new Point2D[]{corner0, corner1, corner2};
    }

    public int[] getBoundary() {
        int[] boundary = new int[4];
        int x0 = (int) Math.round(corners[0].getX());
        int x1 = (int) Math.round(corners[1].getX());
        int x2 = (int) Math.round(corners[2].getX());
        int y0 = (int) Math.round(corners[0].getY());
        int y1 = (int) Math.round(corners[1].getY());
        int y2 = (int) Math.round(corners[2].getY());

        boundary[0] = Math.min(Math.min(x0, x1), x2);
        boundary[1] = Math.max(Math.max(x0, x1), x2);
        boundary[2] = Math.min(Math.min(y0, y1), y2);
        boundary[3] = Math.max(Math.max(y0, y1), y2);

        return boundary;
    }

    @Test
    void testGetBoundaryHappyPath() throws Exception {
        Point2D corner0 = new Point2D.Double(1.0, 1.0);
        Point2D corner1 = new Point2D.Double(3.0, 4.0);
        Point2D corner2 = new Point2D.Double(2.0, 2.0);
        ShadedTriangle_getBoundary_Test receiver = new ShadedTriangle_getBoundary_Test(corner0, corner1, corner2);
        int[] boundary = receiver.getBoundary();
        assertArrayEquals(new int[]{1, 3, 1, 4}, boundary);
    }

    @Test
    void testGetBoundaryNegativeCoordinates() throws Exception {
        Point2D corner0 = new Point2D.Double(-3.0, -1.0);
        Point2D corner1 = new Point2D.Double(-1.0, -4.0);
        Point2D corner2 = new Point2D.Double(-2.0, -2.0);
        ShadedTriangle_getBoundary_Test receiver = new ShadedTriangle_getBoundary_Test(corner0, corner1, corner2);
        int[] boundary = receiver.getBoundary();
        assertArrayEquals(new int[]{-3, -1, -4, -1}, boundary);
    }

    @Test
    void testGetBoundaryMixedCoordinates() throws Exception {
        Point2D corner0 = new Point2D.Double(-1.0, 2.0);
        Point2D corner1 = new Point2D.Double(2.0, -3.0);
        Point2D corner2 = new Point2D.Double(0.0, 1.0);
        ShadedTriangle_getBoundary_Test receiver = new ShadedTriangle_getBoundary_Test(corner0, corner1, corner2);
        int[] boundary = receiver.getBoundary();
        assertArrayEquals(new int[]{-1, 2, -3, 2}, boundary);
    }
}