package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_setChangeXs_Test {

    @Test
    public void happyPathSetChangeXs() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[1];
        changeXs[0] = new PDNumberFormatDictionary();
        instance.setChangeXs(changeXs);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.X));
    }

    @Test
    public void emptyArraySetChangeXs() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[0];
        instance.setChangeXs(changeXs);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.X));
        Assertions.assertTrue(instance.getCOSObject().getItem(COSName.X) instanceof COSArray);
        Assertions.assertEquals(0, ((COSArray) instance.getCOSObject().getItem(COSName.X)).size());
    }

    @Test
    public void nullInputSetChangeXs() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = null; // TODO: No construction provided
        Assertions.assertThrows(NullPointerException.class, () -> instance.setChangeXs(changeXs));
    }
}