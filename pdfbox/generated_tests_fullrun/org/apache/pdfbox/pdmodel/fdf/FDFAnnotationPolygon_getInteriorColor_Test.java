package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationPolygon_getInteriorColor_Test {

    @Test
    public void getInteriorColor_validRGBArray_returnsColor() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray array = new COSArray();
        float[] rgbValues = new float[]{0.5f, 0.25f, 0.75f};
        array.setFloatArray(rgbValues);
        dictionary.setItem(COSName.IC, array);
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon(dictionary);

        Color result = instance.getInteriorColor();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(0.5f, 0.25f, 0.75f), result);
    }

    @Test
    public void getInteriorColor_noICEntry_returnsNull() throws Exception {
        COSDictionary dictionary = new COSDictionary(); // An empty dictionary
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon(dictionary);

        Color result = instance.getInteriorColor();

        Assertions.assertNull(result);
    }

    @Test
    public void getInteriorColor_rgbArrayTooShort_returnsNull() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray array = new COSArray();
        float[] rgbValues = new float[]{0.1f, 0.2f}; // Array with less than 3 elements
        array.setFloatArray(rgbValues);
        dictionary.setItem(COSName.IC, array);
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon(dictionary);

        Color result = instance.getInteriorColor();

        Assertions.assertNull(result);
    }
}