package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSDictionary;

public class PDCIDFontType2_getFontMatrix_Test {

    @Test
    void getFontMatrixInitializesOnFirstCall() throws Exception {
        // Setup:
        // The previous error was due to passing null for COSDictionary, which caused a NullPointerException
        // when the PDCIDFont constructor tried to access methods on the null dictionary.
        COSDictionary cosDictionary = new COSDictionary(); 
        org.apache.pdfbox.pdmodel.font.PDType0Font pdType0Font = null; // As per receiver construction
        PDCIDFontType2 instance = new PDCIDFontType2(cosDictionary, pdType0Font);

        // Method calls:
        Matrix resultMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(resultMatrix);
        float[][] actualValues = resultMatrix.getValues();
        float delta = 0.00001f;
        assertEquals(3, actualValues.length);
        assertEquals(3, actualValues[0].length);
        assertEquals(0.001f, actualValues[0][0], delta);
        assertEquals(0f, actualValues[0][1], delta);
        assertEquals(0f, actualValues[0][2], delta);
        assertEquals(0f, actualValues[1][0], delta);
        assertEquals(0.001f, actualValues[1][1], delta);
        assertEquals(0f, actualValues[1][2], delta);
        assertEquals(0f, actualValues[2][0], delta);
        assertEquals(0f, actualValues[2][1], delta);
        assertEquals(1f, actualValues[2][2], delta);
    }

    @Test
    void getFontMatrixReturnsSameInstanceOnSubsequentCalls() throws Exception {
        // Setup:
        // The previous error was due to passing null for COSDictionary, which caused a NullPointerException
        // when the PDCIDFont constructor tried to access methods on the null dictionary.
        COSDictionary cosDictionary = new COSDictionary(); 
        org.apache.pdfbox.pdmodel.font.PDType0Font pdType0Font = null; // As per receiver construction
        PDCIDFontType2 instance = new PDCIDFontType2(cosDictionary, pdType0Font);

        // Method calls:
        Matrix firstMatrix = instance.getFontMatrix();
        Matrix secondMatrix = instance.getFontMatrix();

        // Assertions:
        assertNotNull(firstMatrix);
        assertNotNull(secondMatrix);
        assertSame(firstMatrix, secondMatrix);
    }
}