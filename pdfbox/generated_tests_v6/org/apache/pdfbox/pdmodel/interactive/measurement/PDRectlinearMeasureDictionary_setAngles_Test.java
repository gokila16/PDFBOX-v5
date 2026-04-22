package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_setAngles_Test {

    @Test
    public void happyPathSetAngles() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[2];
        angles[0] = new PDNumberFormatDictionary();
        angles[1] = new PDNumberFormatDictionary();
        instance.setAngles(angles);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.T));
    }

    @Test
    public void emptyArraySetAngles() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] angles = new PDNumberFormatDictionary[0];
        instance.setAngles(angles);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.T));
        Assertions.assertTrue(instance.getCOSObject().getItem(COSName.T) instanceof COSArray);
        Assertions.assertEquals(0, ((COSArray) instance.getCOSObject().getItem(COSName.T)).size());
    }

    @Test
    public void nullArraySetAngles() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] angles = null; // TODO: construct a valid input
        Assertions.assertThrows(NullPointerException.class, () -> instance.setAngles(angles));
    }
}