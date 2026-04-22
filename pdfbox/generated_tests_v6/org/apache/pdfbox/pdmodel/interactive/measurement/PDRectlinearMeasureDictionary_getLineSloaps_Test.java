package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDRectlinearMeasureDictionary_getLineSloaps_Test {

    @Test
    public void happyPathGetLineSloaps() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary1 = new COSDictionary();
        COSDictionary cosDictionary2 = new COSDictionary();
        cosArray.add(cosDictionary1);
        cosArray.add(cosDictionary2);
        instance.getCOSObject().setItem(COSName.S, cosArray);
        PDNumberFormatDictionary[] result = instance.getLineSloaps();
        assertNotNull(result);
        assertEquals(2, result.length);
        assertTrue(result[0] instanceof PDNumberFormatDictionary);
        assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }

    @Test
    public void nullCOSArrayGetLineSloaps() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] result = instance.getLineSloaps();
        assertNull(result);
    }

    @Test
    public void emptyCOSArrayGetLineSloaps() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray cosArray = new COSArray();
        instance.getCOSObject().setItem(COSName.S, cosArray);
        PDNumberFormatDictionary[] result = instance.getLineSloaps();
        assertNotNull(result);
        assertEquals(0, result.length);
    }
}