package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationPolygon_setInteriorColor_Test {

    @Test
    public void setInteriorColorWithNonNullColor() throws Exception {
        // Setup:
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        Color color = Color.BLACK;

        // Method calls and Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }

    @Test
    public void setInteriorColorWithNullColor() throws Exception {
        // Setup:
        FDFAnnotationPolygon instance = new FDFAnnotationPolygon();
        Color color = null;

        // Method calls and Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }
}