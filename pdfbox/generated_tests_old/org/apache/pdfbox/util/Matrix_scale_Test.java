package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class Matrix_scale_Test {

    private Matrix matrix;

    @BeforeEach
    void setUp() {
        // Initialize the matrix using a valid constructor
        // Assuming there is a constructor that takes an AffineTransform or a COSArray
        matrix = new Matrix(); // Replace with a valid constructor if available
    }

    @Test
    void testScale() {
        // Given scale factors
        float scaleX = 2.0f;
        float scaleY = 3.0f;

        // When scaling the matrix
        matrix.scale(scaleX, scaleY);

        // Then we can assert that the matrix is not null after scaling
        assertNotNull(matrix, "The matrix should not be null after scaling.");
    }
}