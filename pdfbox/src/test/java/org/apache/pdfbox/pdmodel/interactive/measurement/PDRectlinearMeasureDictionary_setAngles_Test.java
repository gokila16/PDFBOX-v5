package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.prepress.PDRectlinearMeasureDictionary;
import org.apache.pdfbox.pdmodel.documentinterchange.prepress.PDNumberFormatDictionary;
import java.lang.NullPointerException;
import java.lang.IndexOutOfBoundsException;

public class PDRectlinearMeasureDictionary_setAngles_Test {

    @Test
    public void setAnglesWithNullArrayThrowsNPE() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setAngles((PDNumberFormatDictionary[]) null));
    }

    @Test
    public void setAnglesWithEmptyArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[0];
        instance.setAngles(angles);

        COSDictionary cosObject = instance.getCOSObject();
        COSBase cosBase = cosObject.getItem(COSName.T);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray cosArray = (COSArray) cosBase;
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(0));
    }

    @Test
    public void setAnglesWithSingleElementArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary angle1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[]{angle1};
        instance.setAngles(angles);

        COSDictionary cosObject = instance.getCOSObject();
        COSBase cosBase = cosObject.getItem(COSName.T);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray cosArray = (COSArray) cosBase;
        COSBase object0 = cosArray.getObject(0);
        Assertions.assertNotNull(object0);
        Assertions.assertTrue(object0 instanceof COSDictionary); // Replaced hallucinated method call
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(1));
    }

    @Test
    public void setAnglesWithMultipleElementArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary angle1 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary angle2 = new PDNumberFormatDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[]{angle1, angle2};
        instance.setAngles(angles);

        COSDictionary cosObject = instance.getCOSObject();
        COSBase cosBase = cosObject.getItem(COSName.T);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray cosArray = (COSArray) cosBase;
        COSBase object0 = cosArray.getObject(0);
        Assertions.assertNotNull(object0);
        Assertions.assertTrue(object0 instanceof COSDictionary); // Replaced hallucinated method call
        COSBase object1 = cosArray.getObject(1);
        Assertions.assertNotNull(object1);
        Assertions.assertTrue(object1 instanceof COSDictionary); // Replaced hallucinated method call
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(2));
    }
}