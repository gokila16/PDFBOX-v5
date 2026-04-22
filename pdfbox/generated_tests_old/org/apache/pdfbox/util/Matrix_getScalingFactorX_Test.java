package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.geom.AffineTransform;

class Matrix_getScalingFactorX_Test {

    @Test
    void testGetScalingFactorX_WithNonZeroShear() {
        // Arrange: Create an AffineTransform with specific scaling and shear values
        AffineTransform affineTransform = new AffineTransform(3.0, 4.0, 0.0, 1.0, 0.0, 0.0);
        Matrix matrix = new Matrix(affineTransform);

        // Act: Call the method to get the x-scaling factor
        float scalingFactorX = matrix.getScalingFactorX();

        // Assert: Verify the expected scaling factor
        assertEquals(5.0f, scalingFactorX, "The x-scaling factor should be 5.0 when shear is non-zero.");
    }

    @Test
    void testGetScalingFactorX_WithZeroShear() {
        // Arrange: Create an AffineTransform with no shear
        AffineTransform affineTransform = new AffineTransform(6.0, 0.0, 0.0, 1.0, 0.0, 0.0);
        Matrix matrix = new Matrix(affineTransform);

        // Act: Call the method to get the x-scaling factor
        float scalingFactorX = matrix.getScalingFactorX();

        // Assert: Verify the expected scaling factor
        assertEquals(6.0f, scalingFactorX, "The x-scaling factor should be 6.0 when shear is zero.");
    }

    // Additional test cases can be added here to cover more scenarios
}