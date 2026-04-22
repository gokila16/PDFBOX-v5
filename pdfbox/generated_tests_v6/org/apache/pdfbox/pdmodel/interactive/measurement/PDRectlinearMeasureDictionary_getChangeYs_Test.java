package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDRectlinearMeasureDictionary_getChangeYs_Test {

    @Test
    public void happyPathGetChangeYs() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray y = new COSArray();
        COSDictionary dic1 = new COSDictionary();
        COSDictionary dic2 = new COSDictionary();
        y.add(dic1);
        y.add(dic2);
        instance.getCOSObject().setItem(COSName.Y, y);
        PDNumberFormatDictionary[] result = instance.getChangeYs();
        assertNotNull(result);
        assertEquals(2, result.length);
        assertTrue(result[0] instanceof PDNumberFormatDictionary);
        assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }

    @Test
    public void edgeCaseGetChangeYsEmptyArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray y = new COSArray();
        instance.getCOSObject().setItem(COSName.Y, y);
        PDNumberFormatDictionary[] result = instance.getChangeYs();
        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    public void edgeCaseGetChangeYsNullArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] result = instance.getChangeYs();
        assertNull(result);
    }
}