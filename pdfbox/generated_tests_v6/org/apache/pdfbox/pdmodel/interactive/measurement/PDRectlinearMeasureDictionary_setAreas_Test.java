package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_setAreas_Test {

    @Test
    public void happyPathSetAreas() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] areas = new PDNumberFormatDictionary[1];
        areas[0] = new PDNumberFormatDictionary();
        instance.setAreas(areas);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.A));
    }

    @Test
    public void emptyArraySetAreas() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] areas = new PDNumberFormatDictionary[0];
        instance.setAreas(areas);
        Assertions.assertNull(instance.getCOSObject().getItem(COSName.A));
    }

    @Test
    public void nullInputSetAreas() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] areas = (PDNumberFormatDictionary[]) null; // TODO: construct input
        Assertions.assertThrows(NullPointerException.class, () -> instance.setAreas(areas));
    }
}