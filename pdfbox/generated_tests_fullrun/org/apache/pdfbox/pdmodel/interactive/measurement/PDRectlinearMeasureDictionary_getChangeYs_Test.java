package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDRectlinearMeasureDictionary_getChangeYs_Test {

    @Test
    void getChangeYs_returnsNullWhenYEntryDoesNotExist() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();

        PDNumberFormatDictionary[] result = instance.getChangeYs();

        Assertions.assertNull(result);
    }

    @Test
    void getChangeYs_returnsEmptyArrayWhenYEntryIsEmptyArray() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray emptyArray = new COSArray();
        internalDict.setItem(COSName.Y, emptyArray);

        PDNumberFormatDictionary[] result = instance.getChangeYs();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    void getChangeYs_returnsArrayOfPDNumberFormatDictionaries() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray yArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        yArray.add(dict1);
        yArray.add(dict2);
        internalDict.setItem(COSName.Y, yArray);

        PDNumberFormatDictionary[] result = instance.getChangeYs();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertNotNull(result[0]);
        Assertions.assertNotNull(result[1]);
    }

    @Test
    void getChangeYs_throwsClassCastExceptionWhenArrayContainsNonDictionaryElement() {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray yArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSName nonDictElement = COSName.Y;
        yArray.add(dict1);
        yArray.add(nonDictElement);
        internalDict.setItem(COSName.Y, yArray);

        Executable executable = () -> instance.getChangeYs();

        Assertions.assertThrows(ClassCastException.class, executable);
    }
}