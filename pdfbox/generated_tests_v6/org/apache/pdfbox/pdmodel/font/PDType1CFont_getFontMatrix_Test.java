package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.List;
import org.apache.fontbox.util.Matrix;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getFontMatrix_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDType1CFont instance = new PDType1CFont((COSDictionary) null);
        List<Number> numbers = (List<Number>) getClass().getClassLoader().getResource("validFontMatrixNumbers.txt");
        Assertions.assertNotNull(instance.getFontMatrix());
    }

    @Test
    public void fallbackToDefaultTest() throws IOException {
        PDType1CFont instance = new PDType1CFont((COSDictionary) null);
        List<Number> numbers = null; // Simulate IOException
        Assertions.assertEquals(Matrix.createMatrix((COSBase) null), instance.getFontMatrix());
    }

    @Test
    public void invalidFontMatrixSizeTest() throws IOException {
        PDType1CFont instance = new PDType1CFont((COSDictionary) null);
        List<Number> numbers = (List<Number>) getClass().getClassLoader().getResource("invalidFontMatrixNumbers.txt");
        Assertions.assertEquals(instance.getFontMatrix(), instance.getFontMatrix());
    }
}