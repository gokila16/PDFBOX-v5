package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.util.Arrays;

public class PDAnnotationInk_getInkList_Test
{
    @Test
    public void inkListReturnsEmptyArrayWhenInkListEntryIsMissing() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();

        // Method calls:
        float[][] result = instance.getInkList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void inkListReturnsEmptyArrayWhenInkListEntryIsEmptyArray() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        float[][] emptyInkData = new float[0][0];
        instance.setInkList(emptyInkData);

        // Method calls:
        float[][] result = instance.getInkList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void inkListReturnsCorrectArrayWhenInkListContainsSingleValidPath() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        float[][] inkData = { {10.0f, 20.0f, 30.0f, 40.0f} };
        instance.setInkList(inkData);

        // Method calls:
        float[][] result = instance.getInkList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length);
        Assertions.assertArrayEquals(new float[] {10.0f, 20.0f, 30.0f, 40.0f}, result[0], 0.0f);
    }

    @Test
    public void inkListReturnsCorrectArrayWhenInkListContainsMultipleValidPaths() throws Exception
    {
        // Setup:
        PDAnnotationInk instance = new PDAnnotationInk();
        float[][] inkData = { {10.0f, 20.0f}, {30.0f, 40.0f, 50.0f, 60.0f}, {70.0f, 80.0f} };
        instance.setInkList(inkData);

        // Method calls:
        float[][] result = instance.getInkList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertArrayEquals(new float[] {10.0f, 20.0f}, result[0], 0.0f);
        Assertions.assertArrayEquals(new float[] {30.0f, 40.0f, 50.0f, 60.0f}, result[1], 0.0f);
        Assertions.assertArrayEquals(new float[] {70.0f, 80.0f}, result[2], 0.0f);
    }
}