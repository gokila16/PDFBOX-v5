package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDSoftMask;

public class PDSoftMask_getSubType_Test {

    @Test
    public void getSubType_firstCall_dictionaryHasAlphaSubType() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.S, COSName.ALPHA);
        PDSoftMask instance = new PDSoftMask(dictionary);

        // Method calls:
        COSName result1 = instance.getSubType();
        COSName result2 = instance.getSubType();

        // Assertions:
        Assertions.assertEquals(COSName.ALPHA, result1);
        Assertions.assertEquals(COSName.ALPHA, result2);
    }

    @Test
    public void getSubType_firstCall_dictionaryHasLuminositySubType() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.S, COSName.LUMINOSITY);
        PDSoftMask instance = new PDSoftMask(dictionary);

        // Method calls:
        COSName result1 = instance.getSubType();
        COSName result2 = instance.getSubType();

        // Assertions:
        Assertions.assertEquals(COSName.LUMINOSITY, result1);
        Assertions.assertEquals(COSName.LUMINOSITY, result2);
    }

    @Test
    public void getSubType_firstCall_dictionaryHasNoSubType() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDSoftMask instance = new PDSoftMask(dictionary);

        // Method calls:
        COSName result1 = instance.getSubType();
        COSName result2 = instance.getSubType();

        // Assertions:
        Assertions.assertNull(result1);
        Assertions.assertNull(result2);
    }

    @Test
    public void getSubType_firstCall_nullCOSDictionary() throws Exception {
        // Setup:
        PDSoftMask instance = new PDSoftMask((COSDictionary) null);

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.getSubType());
    }
}