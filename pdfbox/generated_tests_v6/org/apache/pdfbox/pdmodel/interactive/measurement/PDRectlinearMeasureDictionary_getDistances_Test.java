package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_getDistances_Test {

    @Test
    public void happyPathGetDistances() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray d = new COSArray();
        COSDictionary dic1 = new COSDictionary();
        COSDictionary dic2 = new COSDictionary();
        d.add(dic1);
        d.add(dic2);
        instance.getCOSObject().setItem(COSName.D, d);
        PDNumberFormatDictionary[] result = instance.getDistances();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
    }

    @Test
    public void nullDistances() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray d = null;
        instance.getCOSObject().setItem(COSName.D, (COSArray) null);
        PDNumberFormatDictionary[] result = instance.getDistances();
        Assertions.assertNull(result);
    }

    @Test
    public void emptyDistances() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray d = new COSArray();
        instance.getCOSObject().setItem(COSName.D, d);
        PDNumberFormatDictionary[] result = instance.getDistances();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }
}