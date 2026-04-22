package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationSquare_setInteriorColor_Test {

    @Test
    public void setInteriorColor_validColor() throws Exception {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        Color color = Color.BLACK;
        COSArray array = new COSArray();
        array.setFloatArray(color.getRGBColorComponents(null));
        instance.setInteriorColor(color);
        Assertions.assertNotNull(instance.getItem(COSName.IC));
        Assertions.assertArrayEquals(new float[]{0f, 0f, 0f}, instance.getItem(COSName.IC).toFloatArray());
    }

    @Test
    public void setInteriorColor_nullColor() throws Exception {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        Color color = null; // TODO: Handle null color
        Assertions.assertThrows(NullPointerException.class, () -> instance.setInteriorColor(color));
    }

    @Test
    public void setInteriorColor_emptyColor() throws Exception {
        FDFAnnotationSquare instance = new FDFAnnotationSquare();
        Color color = new Color(0, 0, 0, 0); // Fully transparent color
        instance.setInteriorColor(color);
        Assertions.assertNull(instance.getItem(COSName.IC));
    }
}