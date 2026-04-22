package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

public class PDNumberFormatDictionary_setLabelPositionToValue_Test {

    @Test
    public void setLabelPositionToValue_validInput_Scenario() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        instance.setLabelPositionToValue("S");
        Assertions.assertEquals("S", instance.getCOSObject().getString("O"));
    }

    @Test
    public void setLabelPositionToValue_validInput_P_Scenario() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        instance.setLabelPositionToValue("P");
        Assertions.assertEquals("P", instance.getCOSObject().getString("O"));
    }

    @Test
    public void setLabelPositionToValue_invalidInput_Scenario() throws Exception {
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLabelPositionToValue("test"));
    }
}