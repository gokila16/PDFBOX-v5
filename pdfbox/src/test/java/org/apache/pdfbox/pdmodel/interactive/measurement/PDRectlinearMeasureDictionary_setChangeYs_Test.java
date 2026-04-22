package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDRectlinearMeasureDictionary;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDNumberFormatDictionary;

public class PDRectlinearMeasureDictionary_setChangeYs_Test
{
    @Test
    public void setChangeYs_nullArray_throwsNullPointerException()
    {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeYs = null;
        // The method under test iterates through the array without a null check,
        // which will cause a NullPointerException if the array itself is null.
        Assertions.assertThrows(NullPointerException.class, () -> instance.setChangeYs(changeYs));
    }

    @Test
    public void setChangeYs_emptyArray_doesNotThrowException() throws Exception
    {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeYs = new PDNumberFormatDictionary[0];
        Assertions.assertDoesNotThrow(() -> instance.setChangeYs(changeYs));
    }

    @Test
    public void setChangeYs_arrayWithOneElement_doesNotThrowException() throws Exception
    {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeYs = new PDNumberFormatDictionary[1];
        changeYs[0] = new PDNumberFormatDictionary();
        Assertions.assertDoesNotThrow(() -> instance.setChangeYs(changeYs));
    }

    @Test
    public void setChangeYs_arrayWithMultipleElements_doesNotThrowException() throws Exception
    {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeYs = new PDNumberFormatDictionary[2];
        changeYs[0] = new PDNumberFormatDictionary();
        changeYs[1] = new PDNumberFormatDictionary();
        Assertions.assertDoesNotThrow(() -> instance.setChangeYs(changeYs));
    }
}