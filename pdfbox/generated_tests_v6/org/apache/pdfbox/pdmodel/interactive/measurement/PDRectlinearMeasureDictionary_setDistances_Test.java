package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDRectlinearMeasureDictionary_setDistances_Test {

    @Test
    public void happyPathSetDistances() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] distances = new PDNumberFormatDictionary[2];
        distances[0] = new PDNumberFormatDictionary();
        distances[1] = new PDNumberFormatDictionary();
        instance.setDistances(distances);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.D));
    }

    @Test
    public void emptyArraySetDistances() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] distances = new PDNumberFormatDictionary[0];
        instance.setDistances(distances);
        Assertions.assertNull(instance.getCOSObject().getItem(COSName.D));
    }

    @Test
    public void nullInputSetDistances() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] distances = (PDNumberFormatDictionary[]) null; // Cast null to the expected type
        Assertions.assertThrows(NullPointerException.class, () -> instance.setDistances(distances));
    }
}