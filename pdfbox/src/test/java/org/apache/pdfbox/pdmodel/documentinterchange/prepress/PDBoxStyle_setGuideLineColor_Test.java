package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDBoxStyle_setGuideLineColor_Test {

    @Test
    void setGuideLineColorWithNonNullColor() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();
        COSArray expectedCOSArray = new COSArray();
        PDColor color = new PDColor(expectedCOSArray, (org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB) null);

        // Method calls:
        instance.setGuideLineColor(color);
        org.apache.pdfbox.cos.COSBase cosBase = instance.getCOSObject();
        COSDictionary dictionary = (COSDictionary) cosBase;
        org.apache.pdfbox.cos.COSBase actualCOSArray = dictionary.getItem(COSName.C);

        // Assertions:
        // The assertion failed because `expectedCOSArray` (the COSArray created on line 48)
        // was not the same object reference as `actualCOSArray` (which is the result of `color.toCOSArray()`).
        // The method under test stores the result of `color.toCOSArray()`.
        // Therefore, the expected object for `assertSame` should be `color.toCOSArray()`.
        Assertions.assertSame(color.toCOSArray(), actualCOSArray, "The COSArray in the dictionary should be the one from the provided PDColor.");
    }

    @Test
    void setGuideLineColorWithNullColor() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();
        PDColor color = (PDColor) null; // Cast null to PDColor as per constraint 7

        // Method calls:
        instance.setGuideLineColor(color);
        org.apache.pdfbox.cos.COSBase cosBase = instance.getCOSObject();
        COSDictionary dictionary = (COSDictionary) cosBase;
        org.apache.pdfbox.cos.COSBase actualCOSArray = dictionary.getItem(COSName.C);

        // Assertions:
        Assertions.assertNull(actualCOSArray, "The COSArray in the dictionary should be null when a null PDColor is provided.");
    }
}