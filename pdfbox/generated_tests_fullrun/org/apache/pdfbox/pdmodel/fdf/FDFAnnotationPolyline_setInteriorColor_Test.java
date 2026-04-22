package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FDFAnnotationPolyline_setInteriorColor_Test {

    @Test
    void setInteriorColor_withNonNullColor_doesNotThrowException() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        Color color = Color.BLACK;
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }

    @Test
    void setInteriorColor_withNullColor_doesNotThrowException() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        Color color = null;
        Assertions.assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }
}