package org.apache.pdfbox.pdmodel.common;

import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDPageLabels_getCOSObject_Test {

    @Test
    void happyPathTest() throws Exception {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        Map<Integer, COSBase> labels = new HashMap<>();
        labels.put(1, COSInteger.get(10));
        labels.put(2, COSInteger.get(20));
        COSBase result = instance.getCOSObject();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSDictionary);
        Assertions.assertEquals(2, ((COSDictionary) result).getCOSArray(COSName.NUMS).size());
    }

    @Test
    void emptyLabelsTest() throws Exception {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        Map<Integer, COSBase> labels = new HashMap<>();
        instance.setLabels(labels); // Add this line to set the empty labels
        COSBase result = instance.getCOSObject();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSDictionary);
        Assertions.assertEquals(0, ((COSDictionary) result).getCOSArray(COSName.NUMS).size());
    }

    @Test
    void nullLabelsTest() throws Exception {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCOSObject());
    }
}