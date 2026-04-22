package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Arrays;

public class Matrix_getValues_Test {

    @Test
    void getValuesReturnsIdentityMatrixByDefault() throws Exception {
        // Setup:
        Matrix matrix = new Matrix(); // Assuming a default constructor that initializes the internal state to an identity matrix.
        float[][] expectedValues = {
            {1.0f, 0.0f, 0.0f},
            {0.0f, 1.0f, 0.0f},
            {0.0f, 0.0f, 1.0f}
        };
        float delta = 0.0001f;

        // Method calls:
        float[][] actualValues = matrix.getValues();

        // Assertions:
        // Assertions.assertArrayEquals(float[][], float[][], float) comparing `actualValues` with `expectedValues` using `delta`.
        // JUnit 5's Assertions.assertArrayEquals does not have a direct overload for float[][] with a single delta.
        // The standard approach to compare 2D float arrays with a delta is to iterate and assert each inner array.
        for (int i = 0; i < expectedValues.length; i++) {
            Assertions.assertArrayEquals(expectedValues[i], actualValues[i], delta);
        }
    }
}