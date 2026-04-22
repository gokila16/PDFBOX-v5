package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationInk_getInkList_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDAnnotationInk instance = new PDAnnotationInk(); // This line needs to be corrected
        COSArray cosArray = new COSArray();
        // Add valid COSArray objects to cosArray representing paths
        // Example: cosArray.add(new COSArray(new float[]{1.0f, 2.0f, 3.0f}));
        COSDictionary cosDictionary = instance.getCOSObject();
        cosDictionary.setFloatArray(COSName.INKLIST, cosArray.toFloatArray());
        float[][] inkList = instance.getInkList();
        Assertions.assertNotNull(inkList);
        Assertions.assertTrue(inkList.length > 0);
        // Additional assertions to verify the contents of inkList
    }

    @Test
    public void emptyInkListTest() throws Exception {
        PDAnnotationInk instance = new PDAnnotationInk(); // This line needs to be corrected
        // No COSArray is set for INKLIST
        float[][] inkList = instance.getInkList();
        Assertions.assertNotNull(inkList);
        Assertions.assertEquals(0, inkList.length);
    }

    @Test
    public void invalidCOSArrayTest() throws Exception {
        PDAnnotationInk instance = new PDAnnotationInk(); // This line needs to be corrected
        COSArray cosArray = new COSArray();
        cosArray.add(new COSBase() {}); // Adding an invalid COSBase object
        COSDictionary cosDictionary = instance.getCOSObject();
        cosDictionary.setFloatArray(COSName.INKLIST, cosArray.toFloatArray());
        float[][] inkList = instance.getInkList();
        Assertions.assertNotNull(inkList);
        Assertions.assertEquals(1, inkList.length);
        Assertions.assertEquals(0, inkList[0].length);
    }
}