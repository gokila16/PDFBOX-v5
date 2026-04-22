package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_setLineSloaps_Test {

    @Test
    public void setLineSloaps_happyPath() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] lineSloaps = new PDNumberFormatDictionary[2];
        lineSloaps[0] = new PDNumberFormatDictionary();
        lineSloaps[1] = new PDNumberFormatDictionary();
        instance.setLineSloaps(lineSloaps);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.S));
        Assertions.assertEquals(2, ((COSArray) instance.getCOSObject().getItem(COSName.S)).size());
    }

    @Test
    public void setLineSloaps_emptyArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] lineSloaps = new PDNumberFormatDictionary[0];
        instance.setLineSloaps(lineSloaps);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.S));
        Assertions.assertEquals(0, ((COSArray) instance.getCOSObject().getItem(COSName.S)).size());
    }

    @Test
    public void setLineSloaps_nullInput() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] lineSloaps = null; // TODO: No construction provided
        Assertions.assertThrows(NullPointerException.class, () -> instance.setLineSloaps(lineSloaps));
    }
}