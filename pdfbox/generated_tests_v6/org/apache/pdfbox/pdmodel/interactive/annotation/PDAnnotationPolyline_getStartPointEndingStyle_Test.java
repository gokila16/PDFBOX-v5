package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationPolyline_getStartPointEndingStyle_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        COSArray array = new COSArray();
        array.add(COSName.LE); // Simulating a valid line ending style
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setFloatArray(array.toFloatArray());
        String result = instance.getStartPointEndingStyle();
        Assertions.assertEquals("LE_SQUARE", result);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String result = instance.getStartPointEndingStyle();
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    public void edgeCaseTestWithEmptyArray() throws Exception {
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        COSArray array = new COSArray();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setFloatArray(array.toFloatArray());
        String result = instance.getStartPointEndingStyle();
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result);
    }
}