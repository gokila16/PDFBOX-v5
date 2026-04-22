package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType2_getFontMatrix_Test {

    @Test
    public void getFontMatrixReturnsInitializedMatrix() throws Exception {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        Matrix fontMatrix = instance.getFontMatrix();
        Assertions.assertNotNull(fontMatrix);
    }

    @Test
    public void getFontMatrixReturnsSameInstance() throws Exception {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        Matrix firstCallMatrix = instance.getFontMatrix();
        Matrix secondCallMatrix = instance.getFontMatrix();
        Assertions.assertSame(firstCallMatrix, secondCallMatrix);
    }

    @Test
    public void getFontMatrixReturnsCorrectScalingFactors() throws Exception {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        Matrix fontMatrix = instance.getFontMatrix();
        float scalingFactorX = fontMatrix.getScalingFactorX();
        float scalingFactorY = fontMatrix.getScalingFactorY();
        Assertions.assertEquals(0.001f, scalingFactorX);
        Assertions.assertEquals(0.001f, scalingFactorY);
    }
}