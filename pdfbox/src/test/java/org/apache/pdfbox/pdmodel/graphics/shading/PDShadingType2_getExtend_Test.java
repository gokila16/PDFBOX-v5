package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDShadingType2_getExtend_Test
{
    @Test
    public void getExtend_firstCall_returnsArrayFromDictionary() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedArray = new COSArray();
        dictionary.setItem(COSName.EXTEND, expectedArray);
        PDShadingType2 instance = new PDShadingType2(dictionary);

        // Method calls:
        COSArray result = instance.getExtend();

        // Assertions:
        assertSame(expectedArray, result);
    }

    @Test
    public void getExtend_subsequentCall_returnsCachedArray() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedArray = new COSArray();
        dictionary.setItem(COSName.EXTEND, expectedArray);
        PDShadingType2 instance = new PDShadingType2(dictionary);
        // First call to populate the 'extend' field
        instance.getExtend();

        // Method calls:
        COSArray result = instance.getExtend();

        // Assertions:
        assertSame(expectedArray, result);
    }

    @Test
    public void getExtend_firstCall_returnsNullWhenDictionaryHasNoEntry() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDShadingType2 instance = new PDShadingType2(dictionary);

        // Method calls:
        COSArray result = instance.getExtend();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getExtend_subsequentCall_returnsNullWhenDictionaryHasNoEntry() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDShadingType2 instance = new PDShadingType2(dictionary);
        // First call to attempt to populate 'extend' (will be null)
        instance.getExtend();

        // Method calls:
        COSArray result = instance.getExtend();

        // Assertions:
        assertNull(result);
    }
}