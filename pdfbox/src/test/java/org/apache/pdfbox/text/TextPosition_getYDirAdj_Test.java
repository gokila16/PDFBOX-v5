package org.apache.pdfbox.text;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.text.TextPosition;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.font.PDFont;

public class TextPosition_getYDirAdj_Test {

    @Test
    void getYDirAdj_rotationIsZero_returnsPageHeightMinusYLowerLeftRot() throws Exception {
        float pageWidth = 300.0f;
        float pageHeight = 500.0f;
        float rotation = 0.0f;
        // The TextPosition constructor arguments were incorrectly mapped.
        // The 1st argument is pageRotation, 2nd is pageHeight, 3rd is pageWidth.
        // The 5th and 6th arguments are endX and endY, which should be 0.0f for this test's expected outcome.
        // The 8th argument is text height, not page rotation.
        TextPosition instance = new TextPosition((int) rotation, pageHeight, pageWidth, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        float result = instance.getYDirAdj();
        Assertions.assertEquals(500.0f, result, 0.001f);
    }

    @Test
    void getYDirAdj_rotationIs180_returnsPageHeightMinusYLowerLeftRot() throws Exception {
        float pageWidth = 300.0f;
        float pageHeight = 500.0f;
        float rotation = 180.0f;
        // Corrected TextPosition constructor arguments as per the analysis.
        TextPosition instance = new TextPosition((int) rotation, pageHeight, pageWidth, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        float result = instance.getYDirAdj();
        Assertions.assertEquals(500.0f, result, 0.001f);
    }

    @Test
    void getYDirAdj_rotationIs90_returnsPageWidthMinusYLowerLeftRot() throws Exception {
        float pageWidth = 300.0f;
        float pageHeight = 500.0f;
        float rotation = 90.0f;
        // Corrected TextPosition constructor arguments as per the analysis.
        TextPosition instance = new TextPosition((int) rotation, pageHeight, pageWidth, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        float result = instance.getYDirAdj();
        Assertions.assertEquals(300.0f, result, 0.001f);
    }
}