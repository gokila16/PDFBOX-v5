package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

class FDFAnnotationPolygon_getInteriorColor_Test {

    @Test
    void getInteriorColor_happyPath() throws Exception {
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f, 0.7f});
        instance.annot = new COSDictionary(); // Initialize annot
        instance.annot.set(COSName.IC, array); // Use set instead of setCOSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(new Color(0.5f, 0.6f, 0.7f), retval);
    }

    @Test
    void getInteriorColor_edgeCase_emptyArray() throws Exception {
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        COSArray array = new COSArray();
        instance.annot = new COSDictionary(); // Initialize annot
        instance.annot.set(COSName.IC, array); // Use set instead of setCOSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNull(retval);
    }

    @Test
    void getInteriorColor_edgeCase_notEnoughValues() throws Exception {
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f}); // Only 2 values
        instance.annot = new COSDictionary(); // Initialize annot
        instance.annot.set(COSName.IC, array); // Use set instead of setCOSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNull(retval);
    }
}