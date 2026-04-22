package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDRectlinearMeasureDictionary_getAngles_Test {

    @Test
    public void testGetAnglesReturnsArrayWhenCOSArrayIsNotNull() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary1 = new COSDictionary();
        COSDictionary cosDictionary2 = new COSDictionary();
        cosArray.add(cosDictionary1);
        cosArray.add(cosDictionary2);
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        instance.getCOSObject().setItem(COSName.T, cosArray);
        PDNumberFormatDictionary[] result = instance.getAngles();
        assertNotNull(result);
        assertEquals(2, result.length);
        assertNotNull(result[0]);
        assertNotNull(result[1]);
    }

    @Test
    public void testGetAnglesReturnsNullWhenCOSArrayIsNull() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary cosDictionary = new COSDictionary();
        instance.getCOSObject().setItem(COSName.T, (COSArray) null);
        PDNumberFormatDictionary[] result = instance.getAngles();
        assertNull(result);
    }

    @Test
    public void testGetAnglesHandlesEmptyCOSArray() throws Exception {
        COSArray cosArray = new COSArray();
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        instance.getCOSObject().setItem(COSName.T, cosArray);
        PDNumberFormatDictionary[] result = instance.getAngles();
        assertNotNull(result);
        assertEquals(0, result.length);
    }
}