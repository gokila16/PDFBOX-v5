package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType3Font_getFontMatrix_Test {

    @Test
    public void happyPathGetFontMatrix() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType3Font instance = new PDType3Font(dict);
        COSArray matrix = new COSArray();
        Assertions.assertNotNull(instance.getFontMatrix());
    }

    @Test
    public void nullFontMatrix() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDType3Font instance = new PDType3Font(dict);
        COSArray matrix = new COSArray();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getFontMatrix());
    }

    @Test
    public void edgeCaseFontMatrix() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType3Font instance = new PDType3Font(dict);
        COSArray matrix = new COSArray();
        Assertions.assertEquals(Matrix.createMatrix(new COSArray()), instance.getFontMatrix());
    }
}