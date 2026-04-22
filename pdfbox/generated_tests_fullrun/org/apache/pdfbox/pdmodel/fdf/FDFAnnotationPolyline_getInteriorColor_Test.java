package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class FDFAnnotationPolyline_getInteriorColor_Test {

    // Assuming FDFAnnotationPolyline exists and extends PDAnnotationLine
    // For the purpose of this test, we need a concrete FDFAnnotationPolyline class.
    // Since the prompt states "Do NOT recreate or redefine any production class",
    // we will assume FDFAnnotationPolyline is available in the classpath
    // and its constructor initializes an internal COSDictionary.
    // A minimal mock-like class for compilation if FDFAnnotationPolyline is not directly available
    // in the test environment (but not to be included in the final output):
    /*
    static class FDFAnnotationPolyline extends PDAnnotationLine {
        public FDFAnnotationPolyline() {
            super(); // Calls PDAnnotationLine's constructor, which initializes dictionary
        }

        // This method is the one under test, it would be in the actual FDFAnnotationPolyline class
        public Color getInteriorColor() {
            COSArray array = (COSArray) getCOSObject().getDictionaryObject(COSName.IC);
            if (array == null) {
                return null;
            }
            float[] rgb = array.toFloatArray();
            if (rgb.length >= 3) {
                return new Color(rgb[0], rgb[1], rgb[2]);
            }
            return null;
        }
    }
    */

    @Test
    void getInteriorColorReturnsNullWhenICEntryIsMissing() throws Exception {
        // Scenario: Verifies that getInteriorColor returns null when the 'IC' entry is not present in the annotation's dictionary.
        // Covers branches: Branch 1 (false)
        // Setup:
        FDFAnnotationPolyline receiver = new FDFAnnotationPolyline();
        // Assuming FDFAnnotationPolyline extends PDAnnotationLine, and its constructor
        // initializes an internal COSDictionary. By default, the 'IC' entry will be missing.
        // Method calls:
        Color result = receiver.getInteriorColor();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getInteriorColorReturnsColorWhenICEntryHasThreeFloats() throws Exception {
        // Scenario: Verifies that getInteriorColor returns a Color object when the 'IC' entry is a COSArray with three float values.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        FDFAnnotationPolyline receiver = new FDFAnnotationPolyline();
        COSArray cosArray = new COSArray();
        float[] rgbValues = {0.5f, 0.25f, 0.75f};
        cosArray.setFloatArray(rgbValues);
        // The original code failed because FDFAnnotationPolyline cannot be cast to PDAnnotationLine.
        // FDFAnnotationPolyline (via FDFAnnotation) has a getCOSObject() method to access its underlying dictionary.
        COSDictionary dict = receiver.getCOSObject();
        dict.setItem(COSName.IC, cosArray);
        // Method calls:
        Color result = receiver.getInteriorColor();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(0.5f, 0.25f, 0.75f), result);
    }

    @Test
    void getInteriorColorReturnsColorWhenICEntryHasMoreThanThreeFloats() throws Exception {
        // Scenario: Verifies that getInteriorColor returns a Color object using the first three floats when the 'IC' entry is a COSArray with more than three float values.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        FDFAnnotationPolyline receiver = new FDFAnnotationPolyline();
        COSArray cosArray = new COSArray();
        float[] rgbValues = {1.0f, 0.0f, 0.0f, 0.5f}; // RGBA or CMYK, but only RGB used
        cosArray.setFloatArray(rgbValues);
        // The original code failed because FDFAnnotationPolyline cannot be cast to PDAnnotationLine.
        // FDFAnnotationPolyline (via FDFAnnotation) has a getCOSObject() method to access its underlying dictionary.
        COSDictionary dict = receiver.getCOSObject();
        dict.setItem(COSName.IC, cosArray);
        // Method calls:
        Color result = receiver.getInteriorColor();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(1.0f, 0.0f, 0.0f), result);
    }

    @Test
    void getInteriorColorReturnsNullWhenICEntryHasFewerThanThreeFloats() throws Exception {
        // Scenario: Verifies that getInteriorColor returns null when the 'IC' entry is a COSArray with fewer than three float values.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        FDFAnnotationPolyline receiver = new FDFAnnotationPolyline();
        COSArray cosArray = new COSArray();
        float[] rgbValues = {0.1f, 0.2f}; // Only two floats
        cosArray.setFloatArray(rgbValues);
        // The original code failed because FDFAnnotationPolyline cannot be cast to PDAnnotationLine.
        // FDFAnnotationPolyline (via FDFAnnotation) has a getCOSObject() method to access its underlying dictionary.
        COSDictionary dict = receiver.getCOSObject();
        dict.setItem(COSName.IC, cosArray);
        // Method calls:
        Color result = receiver.getInteriorColor();
        // Assertions:
        Assertions.assertNull(result);
    }
}