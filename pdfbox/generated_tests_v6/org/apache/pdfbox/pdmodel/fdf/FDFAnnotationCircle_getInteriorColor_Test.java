package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class FDFAnnotationCircle_getInteriorColor_Test {

    @Test
    void happyPathTest() throws Exception {
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f, 0.7f});
        instance.annot.setItem(COSName.IC, array); // Corrected method call
        Color retval = instance.getInteriorColor();
        assertNotNull(retval);
        assertEquals(new Color(0.5f, 0.6f, 0.7f), retval);
    }

    @Test
    void edgeCaseTest() throws Exception {
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        COSArray array = new COSArray();
        instance.annot.setItem(COSName.IC, array); // Corrected method call
        Color retval = instance.getInteriorColor();
        assertNull(retval);
    }

    @Test
    void invalidArrayLengthTest() throws Exception {
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f}); // Only two elements
        instance.annot.setItem(COSName.IC, array); // Corrected method call
        Color retval = instance.getInteriorColor();
        assertNull(retval);
    }
}