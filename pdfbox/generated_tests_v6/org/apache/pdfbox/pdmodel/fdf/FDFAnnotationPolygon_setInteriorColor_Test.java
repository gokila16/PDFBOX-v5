package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationPolygon_setInteriorColor_Test {

    @Test
    public void setInteriorColor_validColor_setsColorSuccessfully() throws Exception {
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        Color color = Color.BLACK;
        COSArray array = new COSArray();
        array.setFloatArray(color.getRGBColorComponents(null));
        Assertions.assertNotNull(instance.annot.getItem(COSName.IC));
        float[] actualColor = instance.annot.getItem(COSName.IC).toFloatArray();
        Assertions.assertArrayEquals(array.toFloatArray(), actualColor);
    }

    @Test
    public void setInteriorColor_nullColor_doesNotSetColor() throws Exception {
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        Color color = null;
        instance.setInteriorColor(color);
        Assertions.assertNull(instance.annot.getItem(COSName.IC));
    }

    @Test
    public void setInteriorColor_emptyColorString_throwsException() {
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        Color color = null; // TODO: Construct a color from an empty string
        Assertions.assertThrows(NullPointerException.class, () -> instance.setInteriorColor(color));
    }
}