package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class Matrix_getScalingFactorY_Test {

    // Assuming Matrix class is available in the same package or imported.
    // Placeholder for Matrix class structure based on the test plan:
    // class Matrix {
    //     private final float[] single = new float[6];
    //
    //     public Matrix(float a, float b, float c, float d, float e, float f) {
    //         single[0] = a;
    //         single[1] = b;
    //         single[2] = c;
    //         single[3] = d;
    //         single[4] = e;
    //         single[5] = f;
    //     }
    //
    //     public float getScalingFactorY() {
    //         if (Float.compare(single[3], 0.0f) != 0) {
    //             return (float) Math.sqrt(Math.pow(single[3], 2) + Math.pow(single[4], 2));
    //         } else {
    //             return single[4];
    //         }
    //     }
    // }

    @Test
    void getScalingFactorY_single3NonZero_positiveValues() throws Exception {
        // Scenario: Verifies the y-scaling factor when single[3] is positive and non-zero, and single[4] is positive or zero.
        // Covers branches: Branch 1 (taken)
        // Setup:
        float a = 1.0f;
        float b = 0.0f;
        float c = 0.0f;
        float d = 3.0f; // single[3]
        float e = 4.0f; // single[4]
        float f = 1.0f;
        Matrix matrix1 = new Matrix(a, b, c, d, e, f);

        d = 5.0f;
        e = 0.0f;
        Matrix matrix2 = new Matrix(a, b, c, d, e, f);
        // Method calls:
        float result1 = matrix1.getScalingFactorY();
        float result2 = matrix2.getScalingFactorY();
        // Assertions:
        Assertions.assertEquals(5.0f, result1, 1e-4f);
        Assertions.assertEquals(5.0f, result2, 1e-4f);
    }

    @Test
    void getScalingFactorY_single3NonZero_negativeValues() throws Exception {
        // Scenario: Verifies the y-scaling factor when single[3] is negative and non-zero, and single[4] is negative or zero.
        // Covers branches: Branch 1 (taken)
        // Setup:
        float a = 1.0f;
        float b = 0.0f;
        float c = 0.0f;
        float d = -3.0f; // single[3]
        float e = -4.0f; // single[4]
        float f = 1.0f;
        Matrix matrix1 = new Matrix(a, b, c, d, e, f);

        d = -5.0f;
        e = 0.0f;
        Matrix matrix2 = new Matrix(a, b, c, d, e, f);
        // Method calls:
        float result1 = matrix1.getScalingFactorY();
        float result2 = matrix2.getScalingFactorY();
        // Assertions:
        Assertions.assertEquals(5.0f, result1, 1e-4f);
        Assertions.assertEquals(5.0f, result2, 1e-4f);
    }

    @Test
    void getScalingFactorY_single3NonZero_mixedSignValues() throws Exception {
        // Scenario: Verifies the y-scaling factor when single[3] is non-zero and single[4] has a mixed sign.
        // Covers branches: Branch 1 (taken)
        // Setup:
        float a = 1.0f;
        float b = 0.0f;
        float c = 0.0f;
        float d = 3.0f; // single[3]
        float e = -4.0f; // single[4]
        float f = 1.0f;
        Matrix matrix1 = new Matrix(a, b, c, d, e, f);

        d = -3.0f;
        e = 4.0f;
        Matrix matrix2 = new Matrix(a, b, c, d, e, f);
        // Method calls:
        float result1 = matrix1.getScalingFactorY();
        float result2 = matrix2.getScalingFactorY();
        // Assertions:
        Assertions.assertEquals(5.0f, result1, 1e-4f);
        Assertions.assertEquals(5.0f, result2, 1e-4f);
    }

    @Test
    void getScalingFactorY_single3NonZero_edgeCases() throws Exception {
        // Scenario: Verifies the y-scaling factor with edge case float values for single[3] (non-zero) and single[4].
        // Covers branches: Branch 1 (taken)
        // Setup:
        float a = 1.0f;
        float b = 0.0f;
        float c = 0.0f;
        float f = 1.0f;

        // Large value for d, e is zero
        float d1 = Float.MAX_VALUE;
        float e1 = 0.0f;
        Matrix matrix1 = new Matrix(a, b, c, d1, e1, f);

        // Smallest normal value for d, e is zero
        float d2 = Float.MIN_NORMAL;
        float e2 = 0.0f;
        Matrix matrix2 = new Matrix(a, b, c, d2, e2, f);

        // d is non-zero, e is NaN
        float d3 = 1.0f;
        float e3 = Float.NaN;
        Matrix matrix3 = new Matrix(a, b, c, d3, e3, f);

        // d is NaN, e is non-zero
        float d4 = Float.NaN;
        float e4 = 1.0f;
        Matrix matrix4 = new Matrix(a, b, c, d4, e4, f);

        // d is non-zero, e is Infinity
        float d5 = 1.0f;
        float e5 = Float.POSITIVE_INFINITY;
        Matrix matrix5 = new Matrix(a, b, c, d5, e5, f);

        // d is Infinity, e is non-zero
        float d6 = Float.POSITIVE_INFINITY;
        float e6 = 1.0f;
        Matrix matrix6 = new Matrix(a, b, c, d6, e6, f);
        // Method calls:
        float result1 = matrix1.getScalingFactorY();
        float result2 = matrix2.getScalingFactorY();
        float result3 = matrix3.getScalingFactorY();
        float result4 = matrix4.getScalingFactorY();
        float result5 = matrix5.getScalingFactorY();
        float result6 = matrix6.getScalingFactorY();
        // Assertions:
        Assertions.assertEquals(Float.MAX_VALUE, result1, 1e-4f);
        Assertions.assertEquals(Float.MIN_NORMAL, result2, 1e-4f);
        Assertions.assertEquals(Float.NaN, result3);
        Assertions.assertEquals(Float.NaN, result4);
        Assertions.assertEquals(Float.POSITIVE_INFINITY, result5);
        Assertions.assertEquals(Float.POSITIVE_INFINITY, result6);
    }

    @Test
    void getScalingFactorY_single3Zero_variousSingle4Values() throws Exception {
        // Scenario: Verifies the y-scaling factor when single[3] is zero (including -0.0f) and single[4] has various values.
        // Covers branches: Branch 1 (not taken)
        // Setup:
        float a = 1.0f;
        float b = 0.0f;
        float c = 0.0f;
        float f = 1.0f;

        // d is 0.0f, e is positive
        float d1 = 0.0f; // single[3]
        float e1 = 7.0f; // single[4]
        Matrix matrix1 = new Matrix(a, b, c, d1, e1, f);

        // d is 0.0f, e is negative
        float d2 = 0.0f;
        float e2 = -7.0f;
        Matrix matrix2 = new Matrix(a, b, c, d2, e2, f);

        // d is 0.0f, e is 0.0f
        float d3 = 0.0f;
        float e3 = 0.0f;
        Matrix matrix3 = new Matrix(a, b, c, d3, e3, f);

        // d is -0.0f, e is positive
        float d4 = -0.0f;
        float e4 = 7.0f;
        Matrix matrix4 = new Matrix(a, b, c, d4, e4, f);

        // d is 0.0f, e is NaN
        float d5 = 0.0f;
        float e5 = Float.NaN;
        Matrix matrix5 = new Matrix(a, b, c, d5, e5, f);

        // d is 0.0f, e is Infinity
        float d6 = 0.0f;
        float e6 = Float.POSITIVE_INFINITY;
        Matrix matrix6 = new Matrix(a, b, c, d6, e6, f);
        // Method calls:
        float result1 = matrix1.getScalingFactorY();
        float result2 = matrix2.getScalingFactorY();
        float result3 = matrix3.getScalingFactorY();
        float result4 = matrix4.getScalingFactorY();
        float result5 = matrix5.getScalingFactorY();
        float result6 = matrix6.getScalingFactorY();
        // Assertions:
        Assertions.assertEquals(7.0f, result1, 1e-4f);
        Assertions.assertEquals(-7.0f, result2, 1e-4f);
        Assertions.assertEquals(0.0f, result3, 1e-4f);
        Assertions.assertEquals(7.0f, result4, 1e-4f);
        Assertions.assertEquals(Float.NaN, result5);
        Assertions.assertEquals(Float.POSITIVE_INFINITY, result6);
    }
}