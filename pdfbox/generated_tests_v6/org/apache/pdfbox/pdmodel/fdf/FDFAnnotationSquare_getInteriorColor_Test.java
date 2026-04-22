package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationSquare_getInteriorColor_Test {

    @Test
    public void happyPathTestGetInteriorColor() throws Exception {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f, 0.7f}); // RGB values
        instance.annot.setItem(COSName.IC, array); // Corrected method to set the COSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertEquals(new Color(0.5f, 0.6f, 0.7f), retval);
    }

    @Test
    public void edgeCaseTestGetInteriorColorWithInsufficientRGB() throws Exception {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f}); // Only 2 values
        instance.annot.setItem(COSName.IC, array); // Corrected method to set the COSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNull(retval);
    }

    @Test
    public void edgeCaseTestGetInteriorColorWithNullArray() throws Exception {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        instance.annot.setItem(COSName.IC, (COSArray) null); // Corrected method to set the COSArray
        Color retval = instance.getInteriorColor();
        Assertions.assertNull(retval);
    }
}