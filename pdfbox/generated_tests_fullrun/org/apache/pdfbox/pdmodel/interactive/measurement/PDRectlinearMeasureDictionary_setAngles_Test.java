package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Arrays; // Not strictly needed, but was in original. Keep for consistency if not harmful.

public class PDRectlinearMeasureDictionary_setAngles_Test {

    @Test
    public void setAnglesWithNullArrayThrowsNPE() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] angles = null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setAngles(angles));

        // Assertions:
        // NullPointerException is thrown. (Verified by assertThrows)
    }

    @Test
    public void setAnglesWithEmptyArraySetsEmptyCOSArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[0];

        // Method calls:
        instance.setAngles(angles);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSArray result = (COSArray) cosDictionary.getItem(COSName.T);

        // Assertions:
        Assertions.assertNotNull(result);
        // Verify the array is empty by asserting that accessing index 0 throws an IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(0));
    }

    @Test
    public void setAnglesWithSingleElementArraySetsCorrectCOSArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary angle1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[]{angle1};

        // Method calls:
        instance.setAngles(angles);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSArray result = (COSArray) cosDictionary.getItem(COSName.T);

        // Assertions:
        Assertions.assertNotNull(result);
        // Verify that the first element exists and is a COSDictionary.
        Assertions.assertNotNull(result.getObject(0));
        Assertions.assertTrue(result.getObject(0) instanceof COSDictionary);
        // Verify there is only one element by asserting that accessing index 1 throws an IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(1));
    }

    @Test
    public void setAnglesWithMultipleElementsArraySetsCorrectCOSArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary angle1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary angle2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[]{angle1, angle2};

        // Method calls:
        instance.setAngles(angles);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSArray result = (COSArray) cosDictionary.getItem(COSName.T);

        // Assertions:
        Assertions.assertNotNull(result);
        // Verify that the first two elements exist and are COSDictionary instances.
        Assertions.assertNotNull(result.getObject(0));
        Assertions.assertTrue(result.getObject(0) instanceof COSDictionary);
        Assertions.assertNotNull(result.getObject(1));
        Assertions.assertTrue(result.getObject(1) instanceof COSDictionary);
        // Verify there are only two elements by asserting that accessing index 2 throws an IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(2));
    }
}