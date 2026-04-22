package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Matrix;

public class PDType3Font_getFontMatrix_Test
{
    @Test
    public void getFontMatrix_firstCall_validFontMatrixInDict() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray fontMatrixArray = new COSArray();
        fontMatrixArray.add(new COSFloat(1.0f));
        fontMatrixArray.add(new COSFloat(2.0f));
        fontMatrixArray.add(new COSFloat(3.0f));
        fontMatrixArray.add(new COSFloat(4.0f));
        fontMatrixArray.add(new COSFloat(5.0f));
        fontMatrixArray.add(new COSFloat(6.0f));
        dict.setItem(COSName.FONT_MATRIX, fontMatrixArray);
        PDType3Font instance = new PDType3Font(dict);
        float[][] expectedValues = {{1.0f, 2.0f, 0.0f}, {3.0f, 4.0f, 0.0f}, {5.0f, 6.0f, 1.0f}};

        // Method calls:
        Matrix resultMatrix = instance.getFontMatrix();
        float[][] actualValues = resultMatrix.getValues();

        // Assertions:
        Assertions.assertNotNull(resultMatrix);
        Assertions.assertArrayEquals(expectedValues[0], actualValues[0], 0.001f);
        Assertions.assertArrayEquals(expectedValues[1], actualValues[1], 0.001f);
        Assertions.assertArrayEquals(expectedValues[2], actualValues[2], 0.001f);
    }

    @Test
    public void getFontMatrix_firstCall_nullFontMatrixInDict() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.FONT_MATRIX, (COSBase) null);
        PDType3Font instance = new PDType3Font(dict);
        // The default FontMatrix for Type3 fonts is [0.001 0 0 0.001 0 0]
        float[][] expectedValues = {{0.001f, 0.0f, 0.0f}, {0.0f, 0.001f, 0.0f}, {0.0f, 0.0f, 1.0f}};

        // Method calls:
        Matrix resultMatrix = instance.getFontMatrix();
        float[][] actualValues = resultMatrix.getValues();

        // Assertions:
        Assertions.assertNotNull(resultMatrix);
        Assertions.assertArrayEquals(expectedValues[0], actualValues[0], 0.001f);
        Assertions.assertArrayEquals(expectedValues[1], actualValues[1], 0.001f);
        Assertions.assertArrayEquals(expectedValues[2], actualValues[2], 0.001f);
    }

    @Test
    public void getFontMatrix_firstCall_invalidFontMatrixInDict_wrongSize() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray fontMatrixArray = new COSArray();
        fontMatrixArray.add(new COSFloat(1.0f)); // Only one element, not six
        dict.setItem(COSName.FONT_MATRIX, fontMatrixArray);
        PDType3Font instance = new PDType3Font(dict);
        // The default FontMatrix for Type3 fonts is [0.001 0 0 0.001 0 0] when the provided matrix is invalid
        float[][] expectedValues = {{0.001f, 0.0f, 0.0f}, {0.0f, 0.001f, 0.0f}, {0.0f, 0.0f, 1.0f}};

        // Method calls:
        Matrix resultMatrix = instance.getFontMatrix();
        float[][] actualValues = resultMatrix.getValues();

        // Assertions:
        Assertions.assertNotNull(resultMatrix);
        Assertions.assertArrayEquals(expectedValues[0], actualValues[0], 0.001f);
        Assertions.assertArrayEquals(expectedValues[1], actualValues[1], 0.001f);
        Assertions.assertArrayEquals(expectedValues[2], actualValues[2], 0.001f);
    }

    @Test
    public void getFontMatrix_subsequentCall_cachedValueReturned() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray fontMatrixArray = new COSArray();
        fontMatrixArray.add(new COSFloat(7.0f));
        fontMatrixArray.add(new COSFloat(8.0f));
        fontMatrixArray.add(new COSFloat(9.0f));
        fontMatrixArray.add(new COSFloat(10.0f));
        fontMatrixArray.add(new COSFloat(11.0f));
        fontMatrixArray.add(new COSFloat(12.0f));
        dict.setItem(COSName.FONT_MATRIX, fontMatrixArray);
        PDType3Font instance = new PDType3Font(dict);
        Matrix firstCallMatrix = instance.getFontMatrix(); // This call initializes fontMatrix

        // Method calls:
        Matrix secondCallMatrix = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(secondCallMatrix);
        Assertions.assertSame(firstCallMatrix, secondCallMatrix);
    }
}