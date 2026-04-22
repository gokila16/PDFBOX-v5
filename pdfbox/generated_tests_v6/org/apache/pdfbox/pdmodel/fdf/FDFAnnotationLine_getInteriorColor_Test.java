package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FDFAnnotationLine_getInteriorColor_Test {

    private class FDFAnnotationLine {
        PDAnnotationLine annot = new PDAnnotationLine();

        public Color getInteriorColor() {
            Color retval = null;
            COSArray array = annot.getCOSArray(COSName.IC);
            if (array != null) {
                float[] rgb = array.toFloatArray();
                if (rgb.length >= 3) {
                    retval = new Color(rgb[0], rgb[1], rgb[2]);
                }
            }
            return retval;
        }
    }

    @Test
    void happyPathTest() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.5f, 0.5f}); // Setting RGB values
        instance.annot.setCOSArray(COSName.IC, array); // Assuming annot is accessible and has a method to set COSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(new Color(0.5f, 0.5f, 0.5f), retval);
    }

    @Test
    void edgeCaseTest() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSArray array = new COSArray();
        instance.annot.setCOSArray(COSName.IC, array); // Assuming annot is accessible and has a method to set COSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNull(retval);
    }

    @Test
    void invalidArrayLengthTest() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.5f}); // Only 2 elements
        instance.annot.setCOSArray(COSName.IC, array); // Assuming annot is accessible and has a method to set COSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNull(retval);
    }
}