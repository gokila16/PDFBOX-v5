package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationLine_setInteriorColor_Test {

    // Assuming FDFAnnotationLine is a concrete class available in the classpath
    // with a public constructor FDFAnnotationLine() and a public method getInteriorColor()
    // that returns java.awt.Color.

    @Test
    void setInteriorColor_withNonNullColor_setsColorCorrectly() throws Exception {
        // Setup
        FDFAnnotationLine instance = new FDFAnnotationLine();

        // Method calls
        Color expectedColor = Color.BLACK;
        instance.setInteriorColor(expectedColor);
        Color actualColor = instance.getInteriorColor(); // Assuming FDFAnnotationLine has a public getInteriorColor() method

        // Assertions
        Assertions.assertNotNull(actualColor);
        Assertions.assertArrayEquals(expectedColor.getRGBColorComponents((float[]) null), actualColor.getRGBColorComponents((float[]) null), 0.001f);
    }

    @Test
    void setInteriorColor_withNullColor_removesColor() throws Exception {
        // Setup
        FDFAnnotationLine instance = new FDFAnnotationLine();

        // Method calls
        instance.setInteriorColor((Color) null);
        Color actualColor = instance.getInteriorColor(); // Assuming FDFAnnotationLine has a public getInteriorColor() method

        // Assertions
        Assertions.assertNull(actualColor);
    }
}