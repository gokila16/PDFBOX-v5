package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;

public class Matrix_translate_Test {

    @Test
    void translatePositiveValues() throws Exception {
        // Scenario: Verify that translating an identity matrix by positive values correctly updates the translation components.
        // Covers branches: Branch 1
        // Setup:
        Matrix matrix = new Matrix();
        float tx = 10.0f;
        float ty = 20.0f;
        // Method calls:
        matrix.translate(tx, ty);
        // Assertions:
        Assertions.assertEquals(tx, matrix.getTranslateX(), 0.0001f);
        Assertions.assertEquals(ty, matrix.getTranslateY(), 0.0001f);
        Assertions.assertEquals(1.0f, matrix.getScaleX(), 0.0001f);
        Assertions.assertEquals(1.0f, matrix.getScaleY(), 0.0001f);
    }

    @Test
    void translateNegativeValues() throws Exception {
        // Scenario: Verify that translating an identity matrix by negative values correctly updates the translation components.
        // Covers branches: Branch 1
        // Setup:
        Matrix matrix = new Matrix();
        float tx = -5.0f;
        float ty = -15.0f;
        // Method calls:
        matrix.translate(tx, ty);
        // Assertions:
        Assertions.assertEquals(tx, matrix.getTranslateX(), 0.0001f);
        Assertions.assertEquals(ty, matrix.getTranslateY(), 0.0001f);
        Assertions.assertEquals(1.0f, matrix.getScaleX(), 0.0001f);
        Assertions.assertEquals(1.0f, matrix.getScaleY(), 0.0001f);
    }

    @Test
    void translateZeroValues() throws Exception {
        // Scenario: Verify that translating an identity matrix by zero values results in no change to the matrix.
        // Covers branches: Branch 1
        // Setup:
        Matrix matrix = new Matrix();
        float tx = 0.0f;
        float ty = 0.0f;
        // Method calls:
        matrix.translate(tx, ty);
        // Assertions:
        Assertions.assertEquals(0.0f, matrix.getTranslateX(), 0.0001f);
        Assertions.assertEquals(0.0f, matrix.getTranslateY(), 0.0001f);
        Assertions.assertEquals(1.0f, matrix.getScaleX(), 0.0001f);
        Assertions.assertEquals(1.0f, matrix.getScaleY(), 0.0001f);
    }
}