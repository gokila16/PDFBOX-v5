package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.documentinterchange.measurement.PDRectlinearMeasureDictionary;
import org.apache.pdfbox.pdmodel.documentinterchange.measurement.PDNumberFormatDictionary;

public class PDRectlinearMeasureDictionary_getLineSloaps_Test {

    @Test
    public void getLineSloaps_returnsNull_whenSloapsArrayIsNotSet() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // The default COSDictionary for a new PDRectlinearMeasureDictionary instance will not have COSName.S set.

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getLineSloaps();

        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    public void getLineSloaps_returnsEmptyArray_whenSloapsArrayIsEmpty() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary cosDictionary = (COSDictionary) instance.getCOSObject();
        COSArray emptySloapsArray = new COSArray();
        cosDictionary.setItem(COSName.S, emptySloapsArray);

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getLineSloaps();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getLineSloaps_returnsArrayWithOneElement_whenSloapsArrayHasOneDictionary() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary cosDictionary = (COSDictionary) instance.getCOSObject();
        COSArray sloapsArray = new COSArray();
        COSDictionary innerDictionary = new COSDictionary();
        sloapsArray.add((COSBase) innerDictionary);
        cosDictionary.setItem(COSName.S, sloapsArray);

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getLineSloaps();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length);
        Assertions.assertNotNull(result[0]);
        // Further assertions could verify the content of result[0] if PDNumberFormatDictionary had public getters for its internal dictionary.
    }

    @Test
    public void getLineSloaps_returnsArrayWithMultipleElements_whenSloapsArrayHasMultipleDictionaries() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary cosDictionary = (COSDictionary) instance.getCOSObject();
        COSArray sloapsArray = new COSArray();
        COSDictionary innerDictionary1 = new COSDictionary();
        COSDictionary innerDictionary2 = new COSDictionary();
        sloapsArray.add((COSBase) innerDictionary1);
        sloapsArray.add((COSBase) innerDictionary2);
        cosDictionary.setItem(COSName.S, sloapsArray);

        // Method calls:
        PDNumberFormatDictionary[] result = instance.getLineSloaps();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertNotNull(result[0]);
        Assertions.assertNotNull(result[1]);
    }
}