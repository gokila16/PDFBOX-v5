package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationCircle_setInteriorColor_Test {

    @Test
    public void setInteriorColor_validColor_setsColorCorrectly() throws Exception {
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        Color color = Color.BLACK;
        COSArray array = new COSArray();
        array.setFloatArray(color.getRGBColorComponents(new float[3]));
        instance.setInteriorColor(color);
        Assertions.assertArrayEquals(array.toFloatArray(), instance.getInteriorColor().getRGBColorComponents(new float[3]));
    }

    @Test
    public void setInteriorColor_nullColor_doesNotSetColor() throws Exception {
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        instance.setInteriorColor((Color) null);
        Assertions.assertNull(instance.getInteriorColor());
    }

    @Test
    public void setInteriorColor_emptyColor_doesNotSetColor() throws Exception {
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        Color color = new Color(0, 0, 0, 0); // transparent color
        instance.setInteriorColor(color);
        Assertions.assertNotEquals(color, instance.getInteriorColor());
    }
}