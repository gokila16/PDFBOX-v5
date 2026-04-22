package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.geom.Point2D;

// Assuming the existence of a Matrix class with a default constructor
// that initializes an identity matrix, and a transformPoint method.
// For the test to compile, a placeholder Matrix class is needed if not
// already present in the project.
//
// Example placeholder Matrix class (DO NOT INCLUDE IN FINAL OUTPUT):
// class Matrix {
//     // Identity matrix by default
//     float a = 1, b = 0, c = 0, d = 1, e = 0, f = 0;
//
//     public Matrix() {
//         // Default constructor for identity matrix
//     }
//
//     public Point2D.Float transformPoint(float x, float y) {
//         float newX = a * x + c * y + e;
//         float newY = b * x + d * y + f;
//         return new Point22D.Float(newX, newY);
//     }
// }

public class Matrix_transformPoint_Test {

    @Test
    void transformPoint_identityMatrix_returnsSamePoint() throws Exception {
        // Setup:
        Matrix matrix = new Matrix(); // Assuming default constructor initializes an identity matrix
        float x = 10.0f;
        float y = 20.0f;

        // Method calls:
        Point2D.Float result = matrix.transformPoint(x, y);

        // Assertions:
        Assertions.assertEquals(x, result.x, 0.001f);
        Assertions.assertEquals(y, result.y, 0.001f);
    }

    @Test
    void transformPoint_identityMatrix_withZeroCoordinates() throws Exception {
        // Setup:
        Matrix matrix = new Matrix(); // Assuming default constructor initializes an identity matrix
        float x = 0.0f;
        float y = 0.0f;

        // Method calls:
        Point2D.Float result = matrix.transformPoint(x, y);

        // Assertions:
        Assertions.assertEquals(x, result.x, 0.001f);
        Assertions.assertEquals(y, result.y, 0.001f);
    }

    @Test
    void transformPoint_identityMatrix_withNegativeCoordinates() throws Exception {
        // Setup:
        Matrix matrix = new Matrix(); // Assuming default constructor initializes an identity matrix
        float x = -5.0f;
        float y = -15.0f;

        // Method calls:
        Point2D.Float result = matrix.transformPoint(x, y);

        // Assertions:
        Assertions.assertEquals(x, result.x, 0.001f);
        Assertions.assertEquals(y, result.y, 0.001f);
    }

    @Test
    void transformPoint_identityMatrix_withNaNInput() throws Exception {
        // Setup:
        Matrix matrix = new Matrix(); // Assuming default constructor initializes an identity matrix
        float x = Float.NaN;
        float y = 30.0f;

        // Method calls:
        Point2D.Float result = matrix.transformPoint(x, y);

        // Assertions:
        Assertions.assertTrue(Float.isNaN(result.x));
        Assertions.assertTrue(Float.isNaN(result.y)); // Corrected: NaN * 0 + y * 1 + 0 results in NaN
    }

    @Test
    void transformPoint_identityMatrix_withInfinityInput() throws Exception {
        // Setup:
        Matrix matrix = new Matrix(); // Assuming default constructor initializes an identity matrix
        float x = Float.POSITIVE_INFINITY;
        float y = -40.0f;

        // Method calls:
        Point2D.Float result = matrix.transformPoint(x, y);

        // Assertions:
        Assertions.assertEquals(x, result.x, 0.001f);
        Assertions.assertTrue(Float.isNaN(result.y)); // Corrected: Infinity * 0 + y * 1 + 0 results in NaN
    }
}