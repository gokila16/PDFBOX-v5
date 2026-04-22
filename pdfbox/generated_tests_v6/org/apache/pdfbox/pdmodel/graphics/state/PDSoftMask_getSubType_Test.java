package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSoftMask_getSubType_Test {

    @Test
    public void testGetSubTypeReturnsAlpha() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.S, COSName.ALPHA);
        PDSoftMask instance = new PDSoftMask(cosDictionary);
        COSName subType = instance.getSubType();
        Assertions.assertEquals(COSName.ALPHA, subType);
    }

    @Test
    public void testGetSubTypeReturnsLuminosity() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.S, COSName.LUMINOSITY);
        PDSoftMask instance = new PDSoftMask(cosDictionary);
        COSName subType = instance.getSubType();
        Assertions.assertEquals(COSName.LUMINOSITY, subType);
    }

    @Test
    public void testGetSubTypeThrowsExceptionOnNull() throws Exception {
        PDSoftMask instance = new PDSoftMask((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getSubType());
    }
}