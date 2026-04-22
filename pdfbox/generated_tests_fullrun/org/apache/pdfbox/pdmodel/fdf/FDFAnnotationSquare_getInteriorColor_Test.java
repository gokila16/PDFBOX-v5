package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationSquare_getInteriorColor_Test
{
    @Test
    void getInteriorColor_returnsNull_whenCOSArrayIsNull() throws Exception
    {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        Color result = instance.getInteriorColor();
        Assertions.assertNull(result);
    }

    @Test
    void getInteriorColor_returnsNull_whenCOSArrayLengthLessThanThree() throws Exception
    {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSArray colorArray = new COSArray();
        colorArray.setFloatArray(new float[]{0.1f, 0.2f});
        COSDictionary dict = instance.getCOSObject(); // Get the underlying dictionary
        dict.setItem(COSName.IC, colorArray); // Set item on the dictionary
        Color result = instance.getInteriorColor();
        Assertions.assertNull(result);
    }

    @Test
    void getInteriorColor_returnsColor_whenCOSArrayLengthIsThree() throws Exception
    {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSArray colorArray = new COSArray();
        float[] rgbValues = {0.5f, 0.25f, 0.75f};
        colorArray.setFloatArray(rgbValues);
        COSDictionary dict = instance.getCOSObject(); // Get the underlying dictionary
        dict.setItem(COSName.IC, colorArray); // Set item on the dictionary
        Color result = instance.getInteriorColor();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(rgbValues[0], rgbValues[1], rgbValues[2]), result);
    }

    @Test
    void getInteriorColor_returnsColor_whenCOSArrayLengthIsMoreThanThree() throws Exception
    {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSArray colorArray = new COSArray();
        float[] rgbValues = {0.1f, 0.2f, 0.3f, 0.4f};
        colorArray.setFloatArray(rgbValues);
        COSDictionary dict = instance.getCOSObject(); // Get the underlying dictionary
        dict.setItem(COSName.IC, colorArray); // Set item on the dictionary
        Color result = instance.getInteriorColor();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(rgbValues[0], rgbValues[1], rgbValues[2]), result);
    }
}