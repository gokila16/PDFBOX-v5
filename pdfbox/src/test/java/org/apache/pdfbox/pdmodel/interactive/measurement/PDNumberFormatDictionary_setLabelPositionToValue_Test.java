package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDNumberFormatDictionary;

public class PDNumberFormatDictionary_setLabelPositionToValue_Test {

    @Test
    void setLabelPositionToValue_null_setsValueCorrectly() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String labelPositionToValue = null;
        instance.setLabelPositionToValue(labelPositionToValue);
        COSDictionary cosDictionary = instance.getCOSObject();
        String actualValue = cosDictionary.getString(COSName.getPDFName("O"));
        assertEquals(null, actualValue);
    }

    @Test
    void setLabelPositionToValue_S_setsValueCorrectly() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String labelPositionToValue = "S";
        instance.setLabelPositionToValue(labelPositionToValue);
        COSDictionary cosDictionary = instance.getCOSObject();
        String actualValue = cosDictionary.getString(COSName.getPDFName("O"));
        assertEquals("S", actualValue);
    }

    @Test
    void setLabelPositionToValue_P_setsValueCorrectly() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String labelPositionToValue = "P";
        instance.setLabelPositionToValue(labelPositionToValue);
        COSDictionary cosDictionary = instance.getCOSObject();
        String actualValue = cosDictionary.getString(COSName.getPDFName("O"));
        assertEquals("P", actualValue);
    }

    @Test
    void setLabelPositionToValue_invalidString_throwsIllegalArgumentException() {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String labelPositionToValue = "test";
        assertThrows(IllegalArgumentException.class, () -> instance.setLabelPositionToValue(labelPositionToValue));
    }
}