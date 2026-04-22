package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;

public class PDNumberFormatDictionary_setLabelPositionToValue_Test
{
    @Test
    void setLabelPositionToValue_null_setsValue() throws Exception
    {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        instance.setLabelPositionToValue(null);
        COSDictionary cosDictionary = instance.getCOSObject();
        assertEquals((String) null, cosDictionary.getString("O"));
    }

    @Test
    void setLabelPositionToValue_S_setsValue() throws Exception
    {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String labelPositionToValue = "S";
        instance.setLabelPositionToValue(labelPositionToValue);
        COSDictionary cosDictionary = instance.getCOSObject();
        assertEquals("S", cosDictionary.getString("O"));
    }

    @Test
    void setLabelPositionToValue_P_setsValue() throws Exception
    {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String labelPositionToValue = "P";
        instance.setLabelPositionToValue(labelPositionToValue);
        COSDictionary cosDictionary = instance.getCOSObject();
        assertEquals("P", cosDictionary.getString("O"));
    }

    @Test
    void setLabelPositionToValue_invalidString_throwsException()
    {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        String labelPositionToValue = "X";
        assertThrows(IllegalArgumentException.class, () -> instance.setLabelPositionToValue(labelPositionToValue));
    }
}