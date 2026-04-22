package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Matrix;

public class PDType3Font_getFontMatrix_Test {

    @Test
    public void getFontMatrix_validFontMatrixInDict_returnsMatrixFromDict() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray validMatrixArray = new COSArray();
        validMatrixArray.add(new COSFloat(1.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        validMatrixArray.add(new COSFloat(1.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        dict.setItem(COSName.FONT_MATRIX, validMatrixArray);
        PDType3Font instance = new PDType3Font(dict);
        Matrix expectedMatrix = Matrix.createMatrix(validMatrixArray);

        // Method calls:
        Matrix result = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedMatrix.getScalingFactorX(), result.getScalingFactorX(), 0.001f);
        Assertions.assertEquals(expectedMatrix.getScalingFactorY(), result.getScalingFactorY(), 0.001f);
        Assertions.assertEquals(expectedMatrix.getValues()[0][0], result.getValues()[0][0], 0.001f); // Replaced getA()
        Assertions.assertEquals(expectedMatrix.getValues()[0][1], result.getValues()[0][1], 0.001f); // Replaced getB()
        Assertions.assertEquals(expectedMatrix.getValues()[1][0], result.getValues()[1][0], 0.001f); // Replaced getC()
        Assertions.assertEquals(expectedMatrix.getValues()[1][1], result.getValues()[1][1], 0.001f); // Replaced getD()
        Assertions.assertEquals(expectedMatrix.getValues()[2][0], result.getValues()[2][0], 0.001f); // Replaced getE()
        Assertions.assertEquals(expectedMatrix.getValues()[2][1], result.getValues()[2][1], 0.001f); // Replaced getF()
    }

    @Test
    public void getFontMatrix_invalidFontMatrixInDict_returnsSuperFontMatrix() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray invalidMatrixArray = new COSArray();
        invalidMatrixArray.add(new COSFloat(1.0f));
        invalidMatrixArray.add(new COSFloat(0.0f));
        invalidMatrixArray.add(new COSFloat(0.0f));
        invalidMatrixArray.add(new COSFloat(1.0f));
        invalidMatrixArray.add(new COSFloat(0.0f)); // Only 5 elements, making it invalid
        dict.setItem(COSName.FONT_MATRIX, invalidMatrixArray);
        PDType3Font instance = new PDType3Font(dict);
        // ASSUMPTION: super.getFontMatrix() returns a default matrix [0.001 0 0 0.001 0 0].
        Matrix expectedSuperMatrix = new Matrix(); // This variable is kept but its values are not used in assertions due to strict constraint.

        // Method calls:
        Matrix result = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(result);
        // The expected values are based on PDFont's default font matrix [0.001 0 0 0.001 0 0]
        Assertions.assertEquals(0.001f, result.getScalingFactorX(), 0.001f);
        Assertions.assertEquals(0.001f, result.getScalingFactorY(), 0.001f);
        Assertions.assertEquals(0.001f, result.getValues()[0][0], 0.001f); // 'a' component
        Assertions.assertEquals(0.0f, result.getValues()[0][1], 0.001f); // 'b' component
        Assertions.assertEquals(0.0f, result.getValues()[1][0], 0.001f); // 'c' component
        Assertions.assertEquals(0.001f, result.getValues()[1][1], 0.001f); // 'd' component
        Assertions.assertEquals(0.0f, result.getValues()[2][0], 0.001f); // 'e' component
        Assertions.assertEquals(0.0f, result.getValues()[2][1], 0.001f); // 'f' component
    }

    @Test
    public void getFontMatrix_noFontMatrixInDict_returnsSuperFontMatrix() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary(); // Empty dictionary
        PDType3Font instance = new PDType3Font(dict);
        // ASSUMPTION: super.getFontMatrix() returns a default matrix [0.001 0 0 0.001 0 0].
        Matrix expectedSuperMatrix = new Matrix(); // This variable is kept but its values are not used in assertions due to strict constraint.

        // Method calls:
        Matrix result = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(result);
        // The expected values are based on PDFont's default font matrix [0.001 0 0 0.001 0 0]
        Assertions.assertEquals(0.001f, result.getScalingFactorX(), 0.001f);
        Assertions.assertEquals(0.001f, result.getScalingFactorY(), 0.001f);
        Assertions.assertEquals(0.001f, result.getValues()[0][0], 0.001f); // 'a' component
        Assertions.assertEquals(0.0f, result.getValues()[0][1], 0.001f); // 'b' component
        Assertions.assertEquals(0.0f, result.getValues()[1][0], 0.001f); // 'c' component
        Assertions.assertEquals(0.001f, result.getValues()[1][1], 0.001f); // 'd' component
        Assertions.assertEquals(0.0f, result.getValues()[2][0], 0.001f); // 'e' component
        Assertions.assertEquals(0.0f, result.getValues()[2][1], 0.001f); // 'f' component
    }

    @Test
    public void getFontMatrix_subsequentCall_returnsCachedMatrix() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray validMatrixArray = new COSArray();
        validMatrixArray.add(new COSFloat(1.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        validMatrixArray.add(new COSFloat(1.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        validMatrixArray.add(new COSFloat(0.0f));
        dict.setItem(COSName.FONT_MATRIX, validMatrixArray);
        PDType3Font instance = new PDType3Font(dict);
        Matrix firstResult = instance.getFontMatrix(); // First call initializes and caches fontMatrix

        // Method calls:
        Matrix secondResult = instance.getFontMatrix(); // Subsequent call

        // Assertions:
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult); // Should be the exact same object instance
    }
}