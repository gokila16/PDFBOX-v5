package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Matrix_getValues_Test {

    // Mock class to simulate the behavior of the class containing the getValues method
    static class Matrix {
        private float[] single;

        public Matrix(float[] single) {
            this.single = single;
        }

        public float[][] getValues() {
            float[][] retval = new float[3][3];
            retval[0][0] = single[0];
            retval[0][1] = single[1];
            retval[0][2] = single[2];
            retval[1][0] = single[3];
            retval[1][1] = single[4];
            retval[1][2] = single[5];
            retval[2][0] = single[6];
            retval[2][1] = single[7];
            retval[2][2] = single[8];
            return retval;
        }
    }

    @Test
    void testGetValues() {
        // Arrange: Create a single-dimensional array with known values
        float[] inputValues = {1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f};
        Matrix matrix = new Matrix(inputValues);

        // Act: Call the getValues method
        float[][] result = matrix.getValues();

        // Assert: Verify that the result matches the expected 2D array
        float[][] expectedValues = {
            {1.0f, 2.0f, 3.0f},
            {4.0f, 5.0f, 6.0f},
            {7.0f, 8.0f, 9.0f}
        };
        assertArrayEquals(expectedValues, result, "The returned 2D array does not match the expected values.");
    }
}