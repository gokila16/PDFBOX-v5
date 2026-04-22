package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;

import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Matrix_transformPoint_Test {

    @Test
    void testTransformPoint() {
        // Arrange
        AffineTransform affineTransform = new AffineTransform(1.0, 0.0, 0.0, 1.0, 10.0, 20.0); // Identity matrix with translation
        Matrix matrix = new Matrix(affineTransform);
        float inputX = 5.0f;
        float inputY = 3.0f;

        // Act
        Point2D.Float transformedPoint = matrix.transformPoint(inputX, inputY);

        // Assert
        assertEquals(15.0f, transformedPoint.x, "The x-coordinate of the transformed point is incorrect.");
        assertEquals(23.0f, transformedPoint.y, "The y-coordinate of the transformed point is incorrect.");
    }

    @Test
    void testTransformPointWithNegativeCoordinates() {
        // Arrange
        AffineTransform affineTransform = new AffineTransform(1.0, 0.0, 0.0, 1.0, -5.0, -10.0); // Identity matrix with negative translation
        Matrix matrix = new Matrix(affineTransform);
        float inputX = -2.0f;
        float inputY = -3.0f;

        // Act
        Point2D.Float transformedPoint = matrix.transformPoint(inputX, inputY);

        // Assert
        assertEquals(-7.0f, transformedPoint.x, "The x-coordinate of the transformed point is incorrect.");
        assertEquals(-13.0f, transformedPoint.y, "The y-coordinate of the transformed point is incorrect.");
    }

    @Test
    void testTransformPointWithScaling() {
        // Arrange
        AffineTransform affineTransform = new AffineTransform(2.0, 0.0, 0.0, 2.0, 0.0, 0.0); // Scaling matrix
        Matrix matrix = new Matrix(affineTransform);
        float inputX = 1.0f;
        float inputY = 1.0f;

        // Act
        Point2D.Float transformedPoint = matrix.transformPoint(inputX, inputY);

        // Assert
        assertEquals(2.0f, transformedPoint.x, "The x-coordinate of the transformed point is incorrect after scaling.");
        assertEquals(2.0f, transformedPoint.y, "The y-coordinate of the transformed point is incorrect after scaling.");
    }
}