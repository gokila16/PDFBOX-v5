package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Float;

public class Matrix_transform_0_Test {

    // Assuming Matrix has a constructor that takes a float[] for its 'single' field.
    // If not, a setter or other construction method would be needed.
    // The Matrix class itself is not provided, so we assume it exists and its constructor
    // correctly interprets the float[] values as affine transformation matrix components.

    @Test
    void transformPointWithIdentityMatrix() throws Exception {
        // Scenario: Verify that a point remains unchanged when transformed by an identity matrix.
        // Covers branches: Branch 1
        // Setup:
        float[] identityMatrixValues = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f}; // a=1, b=0, c=0, d=1, e=0, f=0
        Matrix matrix = new Matrix(identityMatrixValues);
        Point2D.Float point = new Point2D.Float(10.0f, 20.0f);
        // Method calls:
        matrix.transform(point);
        // Assertions:
        Assertions.assertEquals(10.0f, point.getX(), 0.001f);
        Assertions.assertEquals(20.0f, point.getY(), 0.001f);
    }

    @Test
    void transformPointWithTranslationMatrix() throws Exception {
        // Scenario: Verify that a point is correctly translated by a translation matrix.
        // Covers branches: Branch 1
        // Setup:
        float[] translationMatrixValues = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 5.0f, 10.0f}; // a=1, b=0, c=0, d=1, e=5, f=10
        Matrix matrix = new Matrix(translationMatrixValues);
        Point2D.Float point = new Point2D.Float(10.0f, 20.0f);
        // Method calls:
        matrix.transform(point);
        // Assertions:
        Assertions.assertEquals(15.0f, point.getX(), 0.001f);
        Assertions.assertEquals(30.0f, point.getY(), 0.001f);
    }

    @Test
    void transformPointWithScalingMatrix() throws Exception {
        // Scenario: Verify that a point is correctly scaled by a scaling matrix.
        // Covers branches: Branch 1
        // Setup:
        float[] scalingMatrixValues = {2.0f, 0.0f, 0.0f, 0.0f, 3.0f, 0.0f, 0.0f, 0.0f}; // a=2, b=0, c=0, d=3, e=0, f=0
        Matrix matrix = new Matrix(scalingMatrixValues);
        Point2D.Float point = new Point2D.Float(10.0f, 20.0f);
        // Method calls:
        matrix.transform(point);
        // Assertions:
        Assertions.assertEquals(20.0f, point.getX(), 0.001f);
        Assertions.assertEquals(60.0f, point.getY(), 0.001f);
    }

    @Test
    void transformPointWithRotationMatrix() throws Exception {
        // Scenario: Verify that a point is correctly rotated by a 90-degree clockwise rotation matrix.
        // Covers branches: Branch 1
        // Setup:
        // 90 degrees clockwise rotation matrix: [0, 1, 0], [-1, 0, 0], [0, 0, 1]
        // a=0, b=1, c=-1, d=0, e=0, f=0
        float[] rotationMatrixValues = {0.0f, 1.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        Matrix matrix = new Matrix(rotationMatrixValues);
        Point2D.Float point = new Point2D.Float(10.0f, 0.0f);
        // Method calls:
        matrix.transform(point);
        // Assertions:
        Assertions.assertEquals(0.0f, point.getX(), 0.001f);
        Assertions.assertEquals(-10.0f, point.getY(), 0.001f);
    }

    @Test
    void transformPointWithCombinedMatrix() throws Exception {
        // Scenario: Verify transformation with a matrix combining scaling and translation.
        // Covers branches: Branch 1
        // Setup:
        // Scale by 2, then translate by (5, 10) -> [2, 0, 5], [0, 2, 10], [0, 0, 1]
        // a=2, b=0, c=0, d=2, e=5, f=10
        float[] combinedMatrixValues = {2.0f, 0.0f, 0.0f, 0.0f, 2.0f, 0.0f, 5.0f, 10.0f};
        Matrix matrix = new Matrix(combinedMatrixValues);
        Point2D.Float point = new Point2D.Float(10.0f, 20.0f);
        // Method calls:
        matrix.transform(point);
        // Assertions:
        Assertions.assertEquals(25.0f, point.getX(), 0.001f); // (10*2 + 5)
        Assertions.assertEquals(50.0f, point.getY(), 0.001f); // (20*2 + 10)
    }

    @Test
    void transformNullPointThrowsNullPointerException() throws Exception {
        // Scenario: Verify that calling transform with a null Point2D throws a NullPointerException.
        // Covers branches: Branch 2
        // Setup:
        float[] identityMatrixValues = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f};
        Matrix matrix = new Matrix(identityMatrixValues);
        Point2D nullPoint = (Point2D) null;
        // Method calls:
        // No direct method call, wrapped in lambda for assertThrows
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> matrix.transform(nullPoint));
    }
}