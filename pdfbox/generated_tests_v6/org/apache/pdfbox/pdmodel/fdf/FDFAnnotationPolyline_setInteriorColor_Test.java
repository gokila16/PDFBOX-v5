package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationPolyline_setInteriorColor_Test {

    @Test
    public void testSetInteriorColorWithValidColor() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(); // This line needs to be corrected
        Color color = Color.BLACK;
        instance.setInteriorColor(color);
        Assertions.assertNotNull(instance.getItem(COSName.IC));
        Assertions.assertArrayEquals(new float[]{0f, 0f, 0f}, ((COSArray) instance.getItem(COSName.IC)).toFloatArray());
    }

    @Test
    public void testSetInteriorColorWithNull() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(); // This line needs to be corrected
        Assertions.assertThrows(NullPointerException.class, () -> instance.setInteriorColor(null));
    }

    @Test
    public void testSetInteriorColorWithDifferentColor() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(); // This line needs to be corrected
        Color color = new Color(255, 0, 0); // Red color
        instance.setInteriorColor(color);
        Assertions.assertNotNull(instance.getItem(COSName.IC));
        Assertions.assertArrayEquals(new float[]{1f, 0f, 0f}, ((COSArray) instance.getItem(COSName.IC)).toFloatArray());
    }
}