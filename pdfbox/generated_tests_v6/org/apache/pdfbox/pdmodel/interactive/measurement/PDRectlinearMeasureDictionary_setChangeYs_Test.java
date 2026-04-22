package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_setChangeYs_Test {

    @Test
    public void happyPathSetChangeYs() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeYs = new PDNumberFormatDictionary[2];
        changeYs[0] = new PDNumberFormatDictionary();
        changeYs[1] = new PDNumberFormatDictionary();
        COSArray array = new COSArray();
        array.add(changeYs[0]);
        array.add(changeYs[1]);
        instance.getCOSObject().setItem(COSName.Y, array);
        Assertions.assertEquals(array, instance.getCOSObject().getItem(COSName.Y));
    }

    @Test
    public void edgeCaseEmptyArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeYs = new PDNumberFormatDictionary[0];
        COSArray array = new COSArray();
        instance.getCOSObject().setItem(COSName.Y, array);
        Assertions.assertEquals(array, instance.getCOSObject().getItem(COSName.Y));
    }

    @Test
    public void expectedExceptionNullInput() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeYs = null; // TODO: construct input
        Assertions.assertThrows(NullPointerException.class, () -> instance.setChangeYs(changeYs));
    }
}