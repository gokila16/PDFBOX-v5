package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class FDFAnnotationLine_setInteriorColor_Test {

    @Test
    void setInteriorColor_withNonNullColor() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        Color color = Color.BLACK;
        assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }

    @Test
    void setInteriorColor_withNullColor() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        Color color = null;
        assertDoesNotThrow(() -> instance.setInteriorColor(color));
    }
}