package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class Matrix_transform_1_Test
{
    // Assuming Matrix has a constructor Matrix(float a, float b, float c, float d, float e, float f)
    // Assuming Vector has Vector(float x, float y), getX(), and getY()

    @Test
    public void testTransformIdentityMatrix() throws Exception
    {
        // Setup:
        float[] identityMatrixValues = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        Matrix matrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        Vector inputVector = new Vector(5.0f, 10.0f);

        // Method calls:
        Vector transformedVector = matrix.transform(inputVector);

        // Assertions:
        Assertions.assertEquals(5.0f, transformedVector.getX(), 0.0001f);
        Assertions.assertEquals(10.0f, transformedVector.getY(), 0.0001f);
    }

    @Test
    public void testTransformTranslationMatrix() throws Exception
    {
        // Setup:
        float[] translationMatrixValues = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 2.0f, 3.0f, 1.0f}; // Tx=2, Ty=3
        Matrix matrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 2.0f, 3.0f);
        Vector inputVector = new Vector(5.0f, 10.0f);

        // Method calls:
        Vector transformedVector = matrix.transform(inputVector);

        // Assertions:
        Assertions.assertEquals(7.0f, transformedVector.getX(), 0.0001f);
        Assertions.assertEquals(13.0f, transformedVector.getY(), 0.0001f);
    }

    @Test
    public void testTransformScalingMatrix() throws Exception
    {
        // Setup:
        float[] scalingMatrixValues = {2.0f, 0.0f, 0.0f, 0.0f, 0.5f, 0.0f, 0.0f, 0.0f, 1.0f}; // Sx=2, Sy=0.5
        Matrix matrix = new Matrix(2.0f, 0.0f, 0.0f, 0.5f, 0.0f, 0.0f);
        Vector inputVector = new Vector(5.0f, 10.0f);

        // Method calls:
        Vector transformedVector = matrix.transform(inputVector);

        // Assertions:
        Assertions.assertEquals(10.0f, transformedVector.getX(), 0.0001f);
        Assertions.assertEquals(5.0f, transformedVector.getY(), 0.0001f);
    }

    @Test
    public void testTransformRotation90DegreesCounterClockwise() throws Exception
    {
        // Setup:
        float[] rotationMatrixValues = {0.0f, 1.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f}; // 90 deg CCW
        Matrix matrix = new Matrix(0.0f, 1.0f, -1.0f, 0.0f, 0.0f, 0.0f);
        Vector inputVector = new Vector(5.0f, 10.0f);

        // Method calls:
        Vector transformedVector = matrix.transform(inputVector);

        // Assertions:
        Assertions.assertEquals(-10.0f, transformedVector.getX(), 0.0001f);
        Assertions.assertEquals(5.0f, transformedVector.getY(), 0.0001f);
    }

    @Test
    public void testTransformZeroVectorInput() throws Exception
    {
        // Setup:
        float[] translationMatrixValues = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 2.0f, 3.0f, 1.0f}; // Tx=2, Ty=3
        Matrix matrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 2.0f, 3.0f);
        Vector inputVector = new Vector(0.0f, 0.0f);

        // Method calls:
        Vector transformedVector = matrix.transform(inputVector);

        // Assertions:
        Assertions.assertEquals(2.0f, transformedVector.getX(), 0.0001f);
        Assertions.assertEquals(3.0f, transformedVector.getY(), 0.0001f);
    }

    @Test
    public void testTransformNegativeCoordinatesInput() throws Exception
    {
        // Setup:
        float[] identityMatrixValues = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        Matrix matrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        Vector inputVector = new Vector(-5.0f, -10.0f);

        // Method calls:
        Vector transformedVector = matrix.transform(inputVector);

        // Assertions:
        Assertions.assertEquals(-5.0f, transformedVector.getX(), 0.0001f);
        Assertions.assertEquals(-10.0f, transformedVector.getY(), 0.0001f);
    }

    @Test
    public void testTransformCombinedOperations() throws Exception
    {
        // Setup:
        float[] combinedMatrixValues = {2.0f, 0.0f, 0.0f, 0.0f, 3.0f, 0.0f, 1.0f, 2.0f, 1.0f}; // Scale x by 2, y by 3, then translate by (1,2)
        Matrix matrix = new Matrix(2.0f, 0.0f, 0.0f, 3.0f, 1.0f, 2.0f);
        Vector inputVector = new Vector(1.0f, 1.0f);

        // Method calls:
        Vector transformedVector = matrix.transform(inputVector);

        // Assertions:
        Assertions.assertEquals(3.0f, transformedVector.getX(), 0.0001f); // (1*2 + 1*0 + 1) = 3
        Assertions.assertEquals(5.0f, transformedVector.getY(), 0.0001f); // (1*0 + 1*3 + 2) = 5
    }
}