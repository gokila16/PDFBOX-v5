package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.color.ColorSpace;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDCIEDictionaryBasedColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDTristimulus;

public class PDCIEDictionaryBasedColorSpace_setWhitePoint_Test {

    @Test
    public void setWhitePointThrowsExceptionForNull() throws Exception {
        PDCIEDictionaryBasedColorSpace instance = new PDCalGray();
        PDTristimulus whitepoint = null;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setWhitePoint(whitepoint));
    }

    @Test
    public void setWhitePointSetsValueCorrectly() throws Exception {
        PDCIEDictionaryBasedColorSpace instance = new PDCalGray();
        PDTristimulus whitepoint = new PDTristimulus();
        instance.setWhitePoint(whitepoint);
        // Fix for line 28: instance.getCOSObject() returns COSBase, which needs to be cast to COSDictionary.
        COSDictionary cosDictionary = (COSDictionary) instance.getCOSObject();
        // Fix for line 29: cosDictionary.getItem() returns COSBase, which is a COSArray in this context.
        // This COSArray then needs to be used to construct a new PDTristimulus object.
        PDTristimulus retrievedWhitepoint = new PDTristimulus((COSArray) cosDictionary.getItem(COSName.WHITE_POINT));
        Assertions.assertEquals(whitepoint, retrievedWhitepoint);
    }
}