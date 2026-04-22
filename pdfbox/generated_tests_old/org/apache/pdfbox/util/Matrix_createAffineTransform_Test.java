package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.geom.AffineTransform;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Matrix_createAffineTransform_Test {

    private Matrix matrix;

    @BeforeEach
    void setUp() {
        // Initialize the matrix with specific values for testing
        matrix = new Matrix();
        // Assuming there is a method to set the matrix values
        // Set the values to match the expected translation and scale
        matrix.setValues(1.0, 0.0, 0.0, 1.0, 10.0, 20.0); // Example method to set values
    }

    @Test
    void testCreateAffineTransform() {
        // Act
        AffineTransform affineTransform = matrix.createAffineTransform();

        // Assert
        assertEquals(1.0, affineTransform.getScaleX(), "Expected scaleX to be 1.0");
        assertEquals(1.0, affineTransform.getScaleY(), "Expected scaleY to be 1.0");
        assertEquals(10.0, affineTransform.getTranslateX(), "Expected translation X to be 10.0");
        assertEquals(20.0, affineTransform.getTranslateY(), "Expected translation Y to be 20.0");
        assertEquals(0.0, affineTransform.getShearX(), "Expected shearX to be 0.0");
        assertEquals(0.0, affineTransform.getShearY(), "Expected shearY to be 0.0");
    }
}