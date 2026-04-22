package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class FDFAnnotation_getColor_Test
{
    @Test
    public void getColorReturnsNullWhenNoColorEntry() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFAnnotation annotation = new FDFAnnotationText(dictionary);

        // Method calls:
        Color actualColor = annotation.getColor();

        // Assertions:
        assertNull(actualColor);
    }

    @Test
    public void getColorReturnsNullWhenColorArrayTooShort() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray colorArray = new COSArray();
        float[] rgbValues = {0.5f, 0.5f}; // Array with 2 elements
        colorArray.setFloatArray(rgbValues);
        dictionary.setItem(COSName.C, colorArray);
        FDFAnnotation annotation = new FDFAnnotationText(dictionary);

        // Method calls:
        Color actualColor = annotation.getColor();

        // Assertions:
        assertNull(actualColor);
    }

    @Test
    public void getColorReturnsColorWhenColorArrayHasThreeElements() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray colorArray = new COSArray();
        float[] rgbValues = {1.0f, 0.0f, 0.0f}; // Red color
        colorArray.setFloatArray(rgbValues);
        dictionary.setItem(COSName.C, colorArray);
        FDFAnnotation annotation = new FDFAnnotationText(dictionary);

        // Method calls:
        Color actualColor = annotation.getColor();

        // Assertions:
        assertNotNull(actualColor);
        assertEquals(new Color(1.0f, 0.0f, 0.0f), actualColor);
    }

    @Test
    public void getColorReturnsColorWhenColorArrayHasMoreThanThreeElements() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray colorArray = new COSArray();
        float[] rgbValues = {0.0f, 1.0f, 0.0f, 0.5f}; // Green color with extra element
        colorArray.setFloatArray(rgbValues);
        dictionary.setItem(COSName.C, colorArray);
        FDFAnnotation annotation = new FDFAnnotationText(dictionary);

        // Method calls:
        Color actualColor = annotation.getColor();

        // Assertions:
        assertNotNull(actualColor);
        assertEquals(new Color(0.0f, 1.0f, 0.0f), actualColor);
    }
}