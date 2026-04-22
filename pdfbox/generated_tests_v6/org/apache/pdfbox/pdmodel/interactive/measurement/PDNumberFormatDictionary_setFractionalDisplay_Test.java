package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNumberFormatDictionary_setFractionalDisplay_Test {

    @Test
    public void testSetFractionalDisplayWithValidValue() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        instance.setFractionalDisplay("D");
        Assertions.assertEquals("D", instance.getCOSObject().getString("F"));
    }

    @Test
    public void testSetFractionalDisplayWithNull() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        instance.setFractionalDisplay((String) null);
        Assertions.assertEquals(null, instance.getCOSObject().getString("F"));
    }

    @Test
    public void testSetFractionalDisplayWithInvalidValue() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setFractionalDisplay("invalid"));
    }
}