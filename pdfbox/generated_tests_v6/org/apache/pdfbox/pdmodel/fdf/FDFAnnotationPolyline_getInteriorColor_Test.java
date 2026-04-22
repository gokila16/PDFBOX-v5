package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationPolyline_getInteriorColor_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.5f, 0.5f});
        PDAnnotationLine annot = new PDAnnotationLine();
        annot.setCOSArray(COSName.IC, array);
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(new COSDictionary());
        Assertions.assertEquals(new Color(0.5f, 0.5f, 0.5f), instance.getInteriorColor());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        COSArray array = new COSArray();
        PDAnnotationLine annot = new PDAnnotationLine();
        annot.setCOSArray(COSName.IC, array);
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(new COSDictionary());
        Assertions.assertNull(instance.getInteriorColor());
    }

    @Test
    public void invalidInputTest() throws Exception {
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.5f}); // Only 2 values
        PDAnnotationLine annot = new PDAnnotationLine();
        annot.setCOSArray(COSName.IC, array);
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(new COSDictionary());
        Assertions.assertNull(instance.getInteriorColor());
    }
}