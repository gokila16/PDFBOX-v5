package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.documentinterchange.prepress.PDNumberFormatDictionary;
import java.lang.IllegalArgumentException;

public class PDNumberFormatDictionary_setFractionalDisplay_Test {

    @Test
    void setFractionalDisplayWithNull() throws Exception {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        // Method calls:
        instance.setFractionalDisplay(null);
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions:
        Assertions.assertEquals(null, cosObject.getString(new COSName("F")));
    }

    @Test
    void setFractionalDisplayWithDecimal() throws Exception {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        // Method calls:
        String fractionalDisplay = "D";
        instance.setFractionalDisplay(fractionalDisplay);
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions:
        Assertions.assertEquals("D", cosObject.getString(new COSName("F")));
    }

    @Test
    void setFractionalDisplayWithFraction() throws Exception {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        // Method calls:
        String fractionalDisplay = "F";
        instance.setFractionalDisplay(fractionalDisplay);
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions:
        Assertions.assertEquals("F", cosObject.getString(new COSName("F")));
    }

    @Test
    void setFractionalDisplayWithRound() throws Exception {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        // Method calls:
        String fractionalDisplay = "R";
        instance.setFractionalDisplay(fractionalDisplay);
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions:
        Assertions.assertEquals("R", cosObject.getString(new COSName("F")));
    }

    @Test
    void setFractionalDisplayWithTruncate() throws Exception {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        // Method calls:
        String fractionalDisplay = "T";
        instance.setFractionalDisplay(fractionalDisplay);
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions:
        Assertions.assertEquals("T", cosObject.getString(new COSName("F")));
    }

    @Test
    void setFractionalDisplayWithInvalidValueThrowsException() throws Exception {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        // Method calls:
        String fractionalDisplay = "X";
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setFractionalDisplay(fractionalDisplay));
    }

    @Test
    void setFractionalDisplayWithCaseSensitiveInvalidValueThrowsException() throws Exception {
        // Setup:
        PDNumberFormatDictionary instance = new PDNumberFormatDictionary();
        // Method calls:
        String fractionalDisplay = "d";
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setFractionalDisplay(fractionalDisplay));
    }
}