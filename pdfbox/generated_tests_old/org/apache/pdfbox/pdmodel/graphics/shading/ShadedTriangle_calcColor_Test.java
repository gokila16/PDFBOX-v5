package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;

import java.awt.geom.Point2D;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ShadedTriangle_calcColor_Test {

    @Test
    void testCalcColor_AverageColorForDegreeOne() {
        // Arrange
        Point2D[] corners = new Point2D[]{
                new Point2D.Float(0, 0), // Corner 1
                new Point2D.Float(1, 0), // Corner 2
                new Point2D.Float(0, 1)  // Corner 3
        };
        float[][] colors = new float[][]{
                {1.0f, 0.0f, 0.0f}, // Color 1 (Red)
                {0.0f, 1.0f, 0.0f}, // Color 2 (Green)
                {0.0f, 0.0f, 1.0f}  // Color 3 (Blue)
        };
        ShadedTriangle shadedTriangle = new ShadedTriangle(corners, colors);
        
        // Act
        Point2D targetPoint = new Point2D.Float(0.5f, 0.5f); // Point in the triangle
        float[] calculatedColor = shadedTriangle.calcColor(targetPoint);

        // Assert
        float[] expectedColor = {0.3333f, 0.3333f, 0.3333f}; // Expected average color
        assertArrayEquals(expectedColor, calculatedColor, 0.0001f); // Allowing a small delta for floating point comparison
    }

    @Test
    void testCalcColor_BarycentricInterpolation() {
        // Arrange
        Point2D[] corners = new Point2D[]{
                new Point2D.Float(0, 0), // Corner 1
                new Point2D.Float(1, 0), // Corner 2
                new Point2D.Float(0, 1)  // Corner 3
        };
        float[][] colors = new float[][]{
                {1.0f, 0.0f, 0.0f}, // Color 1 (Red)
                {0.0f, 1.0f, 0.0f}, // Color 2 (Green)
                {0.0f, 0.0f, 1.0f}  // Color 3 (Blue)
        };
        ShadedTriangle shadedTriangle = new ShadedTriangle(corners, colors);

        // Act
        Point2D targetPoint = new Point2D.Float(0.25f, 0.25f); // Point inside the triangle
        float[] calculatedColor = shadedTriangle.calcColor(targetPoint);

        // Assert
        float expectedRed = 0.5f; // Expected color based on barycentric weights
        float expectedGreen = 0.25f;
        float expectedBlue = 0.25f;
        float[] expectedColor = {expectedRed, expectedGreen, expectedBlue};
        assertArrayEquals(expectedColor, calculatedColor, 0.0001f); // Allowing a small delta for floating point comparison
    }
}