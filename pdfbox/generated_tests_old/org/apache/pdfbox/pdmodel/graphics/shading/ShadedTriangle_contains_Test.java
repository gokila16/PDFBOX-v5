package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;

import java.awt.geom.Point2D;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ShadedTriangle_contains_Test {

    @Test
    void testContainsPointInsideTriangle() {
        // Arrange
        Point2D[] corners = {
            new Point2D.Double(0, 0),
            new Point2D.Double(5, 0),
            new Point2D.Double(0, 5)
        };
        float[][] colors = new float[1][3]; // Assuming a placeholder for colors
        ShadedTriangle shadedTriangle = new ShadedTriangle(corners, colors);
        Point2D pointInside = new Point2D.Double(1, 1);

        // Act
        boolean result = shadedTriangle.contains(pointInside);

        // Assert
        assertTrue(result, "The point should be inside the triangle.");
    }

    @Test
    void testContainsPointOnEdgeOfTriangle() {
        // Arrange
        Point2D[] corners = {
            new Point2D.Double(0, 0),
            new Point2D.Double(5, 0),
            new Point2D.Double(0, 5)
        };
        float[][] colors = new float[1][3]; // Assuming a placeholder for colors
        ShadedTriangle shadedTriangle = new ShadedTriangle(corners, colors);
        Point2D pointOnEdge = new Point2D.Double(2.5, 2.5); // This point is on the edge of the triangle

        // Act
        boolean result = shadedTriangle.contains(pointOnEdge);

        // Assert
        assertTrue(result, "The point on the edge should be considered inside the triangle.");
    }

    @Test
    void testContainsPointOutsideTriangle() {
        // Arrange
        Point2D[] corners = {
            new Point2D.Double(0, 0),
            new Point2D.Double(5, 0),
            new Point2D.Double(0, 5)
        };
        float[][] colors = new float[1][3]; // Assuming a placeholder for colors
        ShadedTriangle shadedTriangle = new ShadedTriangle(corners, colors);
        Point2D pointOutside = new Point2D.Double(6, 6);

        // Act
        boolean result = shadedTriangle.contains(pointOutside);

        // Assert
        assertFalse(result, "The point should be outside the triangle.");
    }

    @Test
    void testContainsPointOnVertexOfTriangle() {
        // Arrange
        Point2D[] corners = {
            new Point2D.Double(0, 0),
            new Point2D.Double(5, 0),
            new Point2D.Double(0, 5)
        };
        float[][] colors = new float[1][3]; // Assuming a placeholder for colors
        ShadedTriangle shadedTriangle = new ShadedTriangle(corners, colors);
        Point2D pointOnVertex = new Point2D.Double(0, 0); // This point is a vertex of the triangle

        // Act
        boolean result = shadedTriangle.contains(pointOnVertex);

        // Assert
        assertTrue(result, "The point on the vertex should be considered inside the triangle.");
    }
}