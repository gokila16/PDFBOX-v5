package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.util.Arrays;

public class PDRectlinearMeasureDictionary_getChangeYs_Test
{
    // Assuming PDRectlinearMeasureDictionary and PDNumberFormatDictionary are available on the classpath
    // and PDRectlinearMeasureDictionary has a constructor and getCOSObject() method as implied by the test plan.

    @Test
    public void getChangeYsReturnsNullWhenYEntryIsMissing() throws Exception
    {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assumption: PDRectlinearMeasureDictionary.getCOSObject() returns the internal COSDictionary.
        // For this test, we assume the internal COSDictionary is empty or does not contain COSName.Y.
        // No explicit setup of COSName.Y is performed on the internal dictionary.

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getChangeYs();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getChangeYsReturnsEmptyArrayWhenYArrayIsEmpty() throws Exception
    {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assumption: PDRectlinearMeasureDictionary.getCOSObject() returns the internal COSDictionary.
        COSDictionary internalDictionary = instance.getCOSObject(); // Assuming this method exists and is public.
        COSArray emptyYArray = new COSArray();
        internalDictionary.setItem(COSName.Y, emptyYArray);

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getChangeYs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getChangeYsReturnsArrayWithOneElementWhenYArrayHasOneDictionary() throws Exception
    {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assumption: PDRectlinearMeasureDictionary.getCOSObject() returns the internal COSDictionary.
        COSDictionary internalDictionary = instance.getCOSObject(); // Assuming this method exists and is public.
        COSArray yArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        yArray.add(dict1);
        internalDictionary.setItem(COSName.Y, yArray);

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getChangeYs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length);
        Assertions.assertTrue(result[0] instanceof PDNumberFormatDictionary);
    }

    @Test
    public void getChangeYsReturnsArrayWithMultipleElementsWhenYArrayHasMultipleDictionaries() throws Exception
    {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assumption: PDRectlinearMeasureDictionary.getCOSObject() returns the internal COSDictionary.
        COSDictionary internalDictionary = instance.getCOSObject(); // Assuming this method exists and is public.
        COSArray yArray = new COSArray();
        COSDictionary dictA = new COSDictionary();
        COSDictionary dictB = new COSDictionary();
        yArray.add(dictA);
        yArray.add(dictB);
        internalDictionary.setItem(COSName.Y, yArray);

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getChangeYs();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertTrue(result[0] instanceof PDNumberFormatDictionary);
        Assertions.assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }
}