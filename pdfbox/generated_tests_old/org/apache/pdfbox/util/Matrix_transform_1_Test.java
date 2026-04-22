package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;

class Matrix_transform_1_Test {

    private Matrix matrix;

    @BeforeEach
    void setUp() {
        // Initialize the matrix with an AffineTransform for testing
        AffineTransform affineTransform = new AffineTransform(1, 2, 0, 1, 3, 0);
        matrix = new Matrix(affineTransform); // Use the constructor that accepts AffineTransform
    }

    @Test
    void testTransform_withPositiveCoordinates() {
        // Given a vector with positive coordinates
        Vector inputVector = new Vector(2, 3);
        
        // When transforming the vector
        Vector transformedVector = matrix.transform(inputVector);
        
        // Then the transformed vector should be as expected
        Vector expectedVector = new Vector(5, 7);
        assertVectorsEqual(expectedVector, transformedVector);
    }

    @Test
    void testTransform_withNegativeCoordinates() {
        // Given a vector with negative coordinates
        Vector inputVector = new Vector(-1, -2);
        
        // When transforming the vector
        Vector transformedVector = matrix.transform(inputVector);
        
        // Then the transformed vector should be as expected
        Vector expectedVector = new Vector(2, -4);
        assertVectorsEqual(expectedVector, transformedVector);
    }

    @Test
    void testTransform_withZeroCoordinates() {
        // Given a vector at the origin
        Vector inputVector = new Vector(0, 0);
        
        // When transforming the vector
        Vector transformedVector = matrix.transform(inputVector);
        
        // Then the transformed vector should be as expected
        Vector expectedVector = new Vector(3, 0);
        assertVectorsEqual(expectedVector, transformedVector);
    }

    private void assertVectorsEqual(Vector expected, Vector actual) {
        assertTrue(expected.getX() == actual.getX() && expected.getY() == actual.getY(),
                "Expected vector: (" + expected.getX() + ", " + expected.getY() + 
                "), but was: (" + actual.getX() + ", " + actual.getY() + ")");
    }
}