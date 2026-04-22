package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotation; // Corrected import
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationText; // Added import for concrete subclass
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotation_setColor_Test {

    @Test
    public void setColorWithNonNullColor() throws Exception {
        // Scenario: Verify that setting a non-null Color object correctly stores its RGB components as a COSArray in the annotation dictionary.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        COSDictionary annotDict = new COSDictionary();
        FDFAnnotation annotation = new FDFAnnotationText(annotDict); // Corrected instantiation
        Color inputColor = new Color(255, 0, 0); // Red color
        // Method calls:
        annotation.setColor(inputColor);
        // Assertions:
        COSBase storedColorBase = annotDict.getItem(COSName.C);
        Assertions.assertNotNull(storedColorBase);
        Assertions.assertTrue(storedColorBase instanceof COSArray);
        COSArray storedColorArray = (COSArray) storedColorBase;
        float[] expectedComponents = inputColor.getRGBColorComponents(null);
        float[] actualComponents = storedColorArray.toFloatArray();
        Assertions.assertArrayEquals(expectedComponents, actualComponents, 0.001f);
    }

    @Test
    public void setColorWithNullColor() throws Exception {
        // Scenario: Verify that setting a null Color object removes the color entry from the annotation dictionary.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        COSDictionary annotDict = new COSDictionary();
        // Pre-set a color to ensure it's removed when null is set
        COSArray initialColorArray = new COSArray();
        initialColorArray.setFloatArray(new float[]{0.1f, 0.2f, 0.3f});
        annotDict.setItem(COSName.C, initialColorArray);
        FDFAnnotation annotation = new FDFAnnotationText(annotDict); // Corrected instantiation
        Color inputColor = null;
        // Method calls:
        annotation.setColor(inputColor);
        // Assertions:
        COSBase storedColorBase = annotDict.getItem(COSName.C);
        Assertions.assertNull(storedColorBase);
    }
}