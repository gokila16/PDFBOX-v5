package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Matrix;

public class PDCalRGB_setMatrix_Test {

    @Test
    void setMatrixWithNonNullMatrix() throws Exception {
        // Setup
        PDCalRGB instance = new PDCalRGB();
        Matrix matrix = new Matrix();

        // Assertions
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> instance.setMatrix(matrix));
    }

    @Test
    void setMatrixWithNullMatrix() throws Exception {
        // Setup
        PDCalRGB instance = new PDCalRGB();
        Matrix matrix = null;

        // Assertions
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> instance.setMatrix(matrix));
    }
}