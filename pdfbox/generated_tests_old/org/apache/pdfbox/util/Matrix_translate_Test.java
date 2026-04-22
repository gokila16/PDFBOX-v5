package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Matrix_translate_Test {

    private Matrix matrix;

    @BeforeEach
    void setUp() {
        // Initialize the matrix for testing
        matrix = new Matrix();
        // No need to set to identity, assuming the default constructor initializes it correctly
    }

    @Test
    void testTranslate_PositiveValues() {
        // Given translation values
        float translationX = 5.0f;
        float translationY = 10.0f;

        // When translating the matrix
        matrix.translate(translationX, translationY);

        // Then the resulting matrix should reflect the translation
        float[] expectedSingle = new float[]{1, 0, 0, 0, 1, 0, 5.0f, 10.0f, 1}; // Expected result after translation
        assertArrayEquals(expectedSingle, matrix.getValues(), "The matrix should be translated correctly.");
    }

    @Test
    void testTranslate_NegativeValues() {
        // Given translation values
        float translationX = -3.0f;
        float translationY = -4.0f;

        // When translating the matrix
        matrix.translate(translationX, translationY);

        // Then the resulting matrix should reflect the translation
        float[] expectedSingle = new float[]{1, 0, 0, 0, 1, 0, -3.0f, -4.0f, 1}; // Expected result after translation
        assertArrayEquals(expectedSingle, matrix.getValues(), "The matrix should be translated correctly.");
    }

    @Test
    void testTranslate_ZeroValues() {
        // Given translation values
        float translationX = 0.0f;
        float translationY = 0.0f;

        // When translating the matrix
        matrix.translate(translationX, translationY);

        // Then the resulting matrix should remain unchanged
        float[] expectedSingle = new float[]{1, 0, 0, 0, 1, 0, 0.0f, 0.0f, 1}; // Expected result after no translation
        assertArrayEquals(expectedSingle, matrix.getValues(), "The matrix should remain unchanged when translated by zero.");
    }
}