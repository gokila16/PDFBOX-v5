package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDRectlinearMeasureDictionary_getAreas_Test {

    @Test
    public void happyPathGetAreas() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary1 = new COSDictionary();
        COSDictionary cosDictionary2 = new COSDictionary();
        cosArray.add(cosDictionary1);
        cosArray.add(cosDictionary2);
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        instance.getCOSObject().setItem(COSName.A, cosArray);
        PDNumberFormatDictionary[] result = instance.getAreas();
        assertNotNull(result);
        assertEquals(2, result.length);
        assertTrue(result[0] instanceof PDNumberFormatDictionary);
        assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }

    @Test
    public void edgeCaseGetAreasWithEmptyArray() throws Exception {
        COSArray cosArray = new COSArray();
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        instance.getCOSObject().setItem(COSName.A, cosArray);
        PDNumberFormatDictionary[] result = instance.getAreas();
        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    public void edgeCaseGetAreasWithNullArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] result = instance.getAreas();
        assertNull(result);
    }
}