package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSDictionary;

public class PDCIDFontType2_getFontMatrix_Test {

    @Test
    void getFontMatrixInitialCallInitializesMatrix() throws Exception {
        // Scenario: Verifies that getFontMatrix() initializes and returns a new Matrix object with the expected values on the first call.
        // Covers branches: Branch 1
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2((COSDictionary)null, (PDType0Font)null);

        // Method calls:
        Matrix result = instance.getFontMatrix();

        // Assertions:
        assertNotNull(result);
        assertEquals(0.001f, result.getScalingFactorX());
        assertEquals(0.001f, result.getScalingFactorY());
        float[][] values = result.getValues();
        assertNotNull(values);
        assertEquals(3, values.length);
        assertEquals(2, values[0].length);
        assertEquals(0.001f, values[0][0]);
        assertEquals(0.0f, values[0][1]);
        assertEquals(0.0f, values[1][0]);
        assertEquals(0.001f, values[1][1]);
        assertEquals(0.0f, values[2][0]);
        assertEquals(0.0f, values[2][1]);
    }

    @Test
    void getFontMatrixSubsequentCallReturnsSameInstance() throws Exception {
        // Scenario: Verifies that getFontMatrix() returns the same Matrix object on subsequent calls after the initial initialization.
        // Covers branches: Branch 2
        // Setup:
        PDCIDFontType2 instance = new PDCIDFontType2((COSDictionary)null, (PDType0Font)null);

        // Method calls:
        Matrix firstResult = instance.getFontMatrix();
        Matrix secondResult = instance.getFontMatrix();

        // Assertions:
        assertNotNull(firstResult);
        assertNotNull(secondResult);
        assertSame(firstResult, secondResult);
        assertEquals(0.001f, secondResult.getScalingFactorX());
        assertEquals(0.001f, secondResult.getScalingFactorY());
    }
}