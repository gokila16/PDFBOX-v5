package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;

public class PDBorderStyleDictionary_getWidth_Test {

    @Test
    void getWidthReturnsZeroWhenWIsCOSName() throws Exception {
        // Setup:
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        COSDictionary dictionary = instance.getCOSObject();
        COSName cosNameW = COSName.W;
        // Replaced hallucinated method COSName.getPDFName with an existing COSName constant
        COSName someOtherName = COSName.A; 
        dictionary.setItem(cosNameW, someOtherName);

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(0f, result, 0.001f);
    }

    @Test
    void getWidthReturnsValueWhenWIsCOSInteger() throws Exception {
        // Setup:
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        COSDictionary dictionary = instance.getCOSObject();
        COSName cosNameW = COSName.W;
        COSInteger cosIntegerValue = COSInteger.get(3);
        dictionary.setItem(cosNameW, cosIntegerValue);

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(3.0f, result, 0.001f);
    }

    @Test
    void getWidthReturnsDefaultWhenWIsNotPresent() throws Exception {
        // Setup:
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary();
        // The dictionary is empty by default, so COSName.W is not present.

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(1.0f, result, 0.001f);
    }
}