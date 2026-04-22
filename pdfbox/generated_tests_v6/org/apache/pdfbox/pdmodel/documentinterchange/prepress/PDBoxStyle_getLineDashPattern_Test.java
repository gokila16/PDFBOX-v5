package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDBoxStyle_getLineDashPattern_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDBoxStyle instance = new PDBoxStyle();
        instance.setDictionary(dictionary); // Assuming a method to set the dictionary
        PDLineDashPattern result = instance.getLineDashPattern();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.getCOSObject().toCOSNumberIntegerList().get(0).intValue());
        Assertions.assertEquals(0, result.getCOSObject().toFloatArray()[0]);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        COSArray existingDashPattern = new COSArray();
        existingDashPattern.add(COSInteger.THREE);
        existingDashPattern.add(COSInteger.FIVE);
        COSDictionary dictionary = new COSDictionary();
        dictionary.set(COSName.D, existingDashPattern);
        PDBoxStyle instance = new PDBoxStyle();
        instance.setDictionary(dictionary); // Assuming a method to set the dictionary
        PDLineDashPattern result = instance.getLineDashPattern();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.getCOSObject().toCOSNumberIntegerList().get(0).intValue());
        Assertions.assertEquals(5, result.getCOSObject().toCOSNumberIntegerList().get(1).intValue());
    }

    @Test
    public void nullDictionaryTest() throws Exception {
        PDBoxStyle instance = new PDBoxStyle();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getLineDashPattern());
    }
}