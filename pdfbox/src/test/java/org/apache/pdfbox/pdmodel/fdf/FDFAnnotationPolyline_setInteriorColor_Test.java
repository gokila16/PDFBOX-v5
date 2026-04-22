package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine; // This import is listed in the plan, but not directly used in the test assertions.
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Assuming FDFAnnotationPolyline has a public field 'annot' of type COSDictionary
// or a type that directly exposes getItem(COSName).
// In PDFBox, FDFAnnotation (parent of FDFAnnotationPolyline) has a protected COSDictionary annot field.
// For testing purposes, we assume it's accessible or the test plan implies its behavior.
// The method under test `setInteriorColor` would modify this `annot` field.
// The test accesses `instance.annot.getItem(COSName.IC)` directly, implying `annot` is a COSDictionary.
// We cannot redefine FDFAnnotationPolyline, so we assume its constructor correctly initializes 'annot'.
class FDFAnnotationPolyline_setInteriorColor_Test {

    @Test
    void setInteriorColorWithNonNullColor() throws Exception {
        // Setup:
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        Color color = Color.BLACK;
        float[] expectedRgbComponents = color.getRGBColorComponents(null);

        // Method calls:
        instance.setInteriorColor(color);

        // Assertions:
        COSBase actualCosBase = instance.annot.getItem(COSName.IC);
        Assertions.assertNotNull(actualCosBase);
        Assertions.assertTrue(actualCosBase instanceof COSArray);
        COSArray actualCosArray = (COSArray) actualCosBase;
        float[] actualRgbComponents = actualCosArray.toFloatArray();
        Assertions.assertArrayEquals(expectedRgbComponents, actualRgbComponents, 0.0001f);
    }

    @Test
    void setInteriorColorWithNullColor() throws Exception {
        // Setup:
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        Color color = null;

        // Method calls:
        instance.setInteriorColor(color);

        // Assertions:
        COSBase actualCosBase = instance.annot.getItem(COSName.IC);
        Assertions.assertNull(actualCosBase);
    }
}