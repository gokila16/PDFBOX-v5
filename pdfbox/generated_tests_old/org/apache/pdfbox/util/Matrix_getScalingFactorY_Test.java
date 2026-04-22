package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Matrix_getScalingFactorY_Test {

    private Matrix matrix;

    @BeforeEach
    void setUp() {
        // Assuming the Matrix class has a constructor that accepts the values directly
        matrix = new Matrix(new float[]{0, 0, 0, 0, 0}); // Initialize with default values
    }

    @Test
    void testGetScalingFactorY_WithNonZeroSingle3() {
        // Arrange: Set up the matrix with specific values
        matrix = new Matrix(new float[]{0, 0, 0, 3, 4}); // single[3] = 3.0, single[4] = 4.0

        // Act: Call the method under test
        float scalingFactorY = matrix.getScalingFactorY();

        // Assert: Verify the expected outcome
        assertEquals(5.0f, scalingFactorY, "The scaling factor Y should be the hypotenuse of single[3] and single[4]");
    }

    @Test
    void testGetScalingFactorY_WithZeroSingle3() {
        // Arrange: Set up the matrix with specific values
        matrix = new Matrix(new float[]{0, 0, 0, 0, 4}); // single[3] = 0.0, single[4] = 4.0

        // Act: Call the method under test
        float scalingFactorY = matrix.getScalingFactorY();

        // Assert: Verify the expected outcome
        assertEquals(4.0f, scalingFactorY, "The scaling factor Y should be equal to single[4] when single[3] is zero");
    }

    @Test
    void testGetScalingFactorY_WithNegativeSingle3() {
        // Arrange: Set up the matrix with specific values
        matrix = new Matrix(new float[]{0, 0, 0, -3, 4}); // single[3] = -3.0, single[4] = 4.0

        // Act: Call the method under test
        float scalingFactorY = matrix.getScalingFactorY();

        // Assert: Verify the expected outcome
        assertEquals(5.0f, scalingFactorY, "The scaling factor Y should be the hypotenuse of single[3] and single[4] even if single[3] is negative");
    }
}