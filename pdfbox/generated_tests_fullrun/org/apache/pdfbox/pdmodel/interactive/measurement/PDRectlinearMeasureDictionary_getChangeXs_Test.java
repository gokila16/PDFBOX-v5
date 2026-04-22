package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_getChangeXs_Test {

    @Test
    public void getChangeXs_returnsNull_whenXEntryIsNull() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // The default constructor is assumed to initialize an internal COSDictionary
        // where COSName.X is not present, leading to getCOSArray(COSName.X) returning null.
        PDNumberFormatDictionary[] result = instance.getChangeXs();
        assertNull(result);
    }

    @Test
    public void getChangeXs_returnsEmptyArray_whenXEntryIsEmptyCOSArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray emptyArray = new COSArray();
        // ASSUMPTION: PDRectlinearMeasureDictionary has a public setItem(COSName, COSBase) method
        // to set values in its internal COSDictionary, as required for full branch coverage.
        // Correction: Use getCOSObject() to access the underlying COSDictionary's setItem method.
        instance.getCOSObject().setItem(COSName.X, emptyArray);
        PDNumberFormatDictionary[] result = instance.getChangeXs();
        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    public void getChangeXs_returnsArrayWithOneElement_whenXEntryHasOneDictionary() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary innerDict = new COSDictionary(); // An empty COSDictionary is sufficient for this test.
        COSArray xArray = new COSArray();
        xArray.add(innerDict);
        // ASSUMPTION: PDRectlinearMeasureDictionary has a public setItem(COSName, COSBase) method.
        // Correction: Use getCOSObject() to access the underlying COSDictionary's setItem method.
        instance.getCOSObject().setItem(COSName.X, xArray);
        PDNumberFormatDictionary[] result = instance.getChangeXs();
        assertNotNull(result);
        assertEquals(1, result.length);
        assertNotNull(result[0]);
        assertTrue(result[0] instanceof PDNumberFormatDictionary);
    }

    @Test
    public void getChangeXs_returnsArrayWithMultipleElements_whenXEntryHasMultipleDictionaries() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary innerDict1 = new COSDictionary(); // Empty dictionaries are sufficient.
        COSDictionary innerDict2 = new COSDictionary();
        COSArray xArray = new COSArray();
        xArray.add(innerDict1);
        xArray.add(innerDict2);
        // ASSUMPTION: PDRectlinearMeasureDictionary has a public setItem(COSName, COSBase) method.
        // Correction: Use getCOSObject() to access the underlying COSDictionary's setItem method.
        instance.getCOSObject().setItem(COSName.X, xArray);
        PDNumberFormatDictionary[] result = instance.getChangeXs();
        assertNotNull(result);
        assertEquals(2, result.length);
        assertNotNull(result[0]);
        assertNotNull(result[1]);
        assertTrue(result[0] instanceof PDNumberFormatDictionary);
        assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }
}