package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolylineAppearanceHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationPolyline_getEndPointEndingStyle_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDAnnotationPolyline instance = new PDAnnotationPolyline(); // Assuming PDAnnotationPolyline is a valid class
        COSArray array = new COSArray();
        array.add(COSName.LE); // Assuming LE is a valid constant
        array.add(COSName.LE); // Changed from LE_SOME_STYLE to LE as LE_SOME_STYLE is not defined
        instance.getCOSObject().set(COSName.LE, array); // Assuming set method exists to set the COSArray
        String result = instance.getEndPointEndingStyle();
        Assertions.assertEquals(COSName.LE.getName(), result); // Corrected to getName() for comparison
    }

    @Test
    public void edgeCaseTest() throws Exception {
        PDAnnotationPolyline instance = new PDAnnotationPolyline(); // Assuming PDAnnotationPolyline is a valid class
        instance.getCOSObject().set(COSName.LE, (COSArray) null); // Assuming set method exists to set the COSArray
        String result = instance.getEndPointEndingStyle();
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    public void edgeCaseTestWithEmptyArray() throws Exception {
        PDAnnotationPolyline instance = new PDAnnotationPolyline(); // Assuming PDAnnotationPolyline is a valid class
        COSArray array = new COSArray();
        instance.getCOSObject().set(COSName.LE, array); // Assuming set method exists to set the COSArray
        String result = instance.getEndPointEndingStyle();
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result);
    }
}