package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.Float;

public class Matrix_scale_Test
{
    private static final float DELTA = 0.0001f;

    @Test
    public void scaleWithPositiveFactors() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(2.0f, 3.0f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertEquals(2.0f, result[0], DELTA);
        Assertions.assertEquals(4.0f, result[1], DELTA);
        Assertions.assertEquals(6.0f, result[2], DELTA);
        Assertions.assertEquals(12.0f, result[3], DELTA);
        Assertions.assertEquals(15.0f, result[4], DELTA);
        Assertions.assertEquals(18.0f, result[5], DELTA);
    }

    @Test
    public void scaleWithFractionalFactors() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(10.0f, 20.0f, 30.0f, 40.0f, 50.0f, 60.0f);
        Matrix matrix = new Matrix(10.0f, 20.0f, 30.0f, 40.0f, 50.0f, 60.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(0.5f, 0.25f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertEquals(5.0f, result[0], DELTA);
        Assertions.assertEquals(10.0f, result[1], DELTA);
        Assertions.assertEquals(15.0f, result[2], DELTA);
        Assertions.assertEquals(10.0f, result[3], DELTA);
        Assertions.assertEquals(12.5f, result[4], DELTA);
        Assertions.assertEquals(15.0f, result[5], DELTA);
    }

    @Test
    public void scaleWithOneAsFactors() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(1.0f, 1.0f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertEquals(1.0f, result[0], DELTA);
        Assertions.assertEquals(2.0f, result[1], DELTA);
        Assertions.assertEquals(3.0f, result[2], DELTA);
        Assertions.assertEquals(4.0f, result[3], DELTA);
        Assertions.assertEquals(5.0f, result[4], DELTA);
        Assertions.assertEquals(6.0f, result[5], DELTA);
    }

    @Test
    public void scaleWithZeroAsFactors() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(0.0f, 0.0f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertEquals(0.0f, result[0], DELTA);
        Assertions.assertEquals(0.0f, result[1], DELTA);
        Assertions.assertEquals(0.0f, result[2], DELTA);
        Assertions.assertEquals(0.0f, result[3], DELTA);
        Assertions.assertEquals(0.0f, result[4], DELTA);
        Assertions.assertEquals(0.0f, result[5], DELTA);
    }

    @Test
    public void scaleWithNegativeFactors() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(-1.0f, -2.0f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertEquals(-1.0f, result[0], DELTA);
        Assertions.assertEquals(-2.0f, result[1], DELTA);
        Assertions.assertEquals(-3.0f, result[2], DELTA);
        Assertions.assertEquals(-8.0f, result[3], DELTA);
        Assertions.assertEquals(-10.0f, result[4], DELTA);
        Assertions.assertEquals(-12.0f, result[5], DELTA);
    }

    @Test
    public void scaleWithMixedFactors() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(2.0f, -0.5f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertEquals(2.0f, result[0], DELTA);
        Assertions.assertEquals(4.0f, result[1], DELTA);
        Assertions.assertEquals(6.0f, result[2], DELTA);
        Assertions.assertEquals(-2.0f, result[3], DELTA);
        Assertions.assertEquals(-2.5f, result[4], DELTA);
        Assertions.assertEquals(-3.0f, result[5], DELTA);
    }

    @Test
    public void scaleWithNaNFactor() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(Float.NaN, 2.0f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertTrue(java.lang.Float.isNaN(result[0]));
        Assertions.assertTrue(java.lang.Float.isNaN(result[1]));
        Assertions.assertTrue(java.lang.Float.isNaN(result[2]));
        Assertions.assertEquals(8.0f, result[3], DELTA);
        Assertions.assertEquals(10.0f, result[4], DELTA);
        Assertions.assertEquals(12.0f, result[5], DELTA);
    }

    @Test
    public void scaleWithInfinityFactor() throws Exception
    {
        // Setup: Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        Matrix matrix = new Matrix(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f);
        // Method calls: matrix.scale(float, float)
        matrix.scale(Float.POSITIVE_INFINITY, 2.0f);
        // Assertions:
        float[] result = matrix.getValues()[0];
        Assertions.assertTrue(java.lang.Float.isInfinite(result[0]));
        Assertions.assertTrue(java.lang.Float.isInfinite(result[1]));
        Assertions.assertTrue(java.lang.Float.isInfinite(result[2]));
        Assertions.assertEquals(8.0f, result[3], DELTA);
        Assertions.assertEquals(10.0f, result[4], DELTA);
        Assertions.assertEquals(12.0f, result[5], DELTA);
    }
}