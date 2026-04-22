package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_setDistances_Test {

    @Test
    public void setDistancesWithEmptyArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] distances = new PDNumberFormatDictionary[0];
        // Assumption: PDRectlinearMeasureDictionary.getCOSObject() returns an internal COSDictionary.
        COSDictionary internalDictionary = instance.getCOSObject();

        // Method calls:
        instance.setDistances(distances);
        // Assumption: COSName.D is accessible for retrieving the item.
        COSArray result = (COSArray) internalDictionary.getItem(COSName.D);

        // Assertions:
        Assertions.assertNotNull(result);
        // Assert that the COSArray is empty by checking that accessing index 0 throws an exception.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(0));
    }

    @Test
    public void setDistancesWithSingleElement() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assumption: PDNumberFormatDictionary has a public default constructor.
        PDNumberFormatDictionary distance1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] distances = new PDNumberFormatDictionary[]{distance1};
        // Assumption: PDRectlinearMeasureDictionary.getCOSObject() returns an internal COSDictionary.
        COSDictionary internalDictionary = instance.getCOSObject();

        // Method calls:
        instance.setDistances(distances);
        // Assumption: COSName.D is accessible for retrieving the item.
        COSArray result = (COSArray) internalDictionary.getItem(COSName.D);

        // Assertions:
        Assertions.assertNotNull(result);
        // Assert that an element exists at index 0.
        Assertions.assertNotNull(result.getObject(0));
        // Assert that there is only one element by checking that accessing index 1 throws an exception.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(1));
    }

    @Test
    public void setDistancesWithMultipleElements() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assumption: PDNumberFormatDictionary has a public default constructor.
        PDNumberFormatDictionary distance1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary distance2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] distances = new PDNumberFormatDictionary[]{distance1, distance2};
        // Assumption: PDRectlinearMeasureDictionary.getCOSObject() returns an internal COSDictionary.
        COSDictionary internalDictionary = instance.getCOSObject();

        // Method calls:
        instance.setDistances(distances);
        // Assumption: COSName.D is accessible for retrieving the item.
        COSArray result = (COSArray) internalDictionary.getItem(COSName.D);

        // Assertions:
        Assertions.assertNotNull(result);
        // Assert that elements exist at index 0 and 1.
        Assertions.assertNotNull(result.getObject(0));
        Assertions.assertNotNull(result.getObject(1));
        // Assert that there are only two elements by checking that accessing index 2 throws an exception.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(2));
    }
}