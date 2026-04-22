package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationPolyline_getInteriorColor_Test {

    // FDFAnnotationPolyline is a concrete class that extends PDAnnotationLine,
    // which in turn extends PDAnnotation. PDAnnotation has a protected
    // COSDictionary field 'annotation' and a public method 'getCOSObject()'
    // that returns this dictionary. The default constructor of FDFAnnotationPolyline
    // will initialize this dictionary.

    @Test
    void getInteriorColor_noICEntry() throws Exception {
        // Scenario: The internal COSDictionary does not contain the COSName.IC entry, so getCOSArray returns null.
        // Covers branches: Branch 1, Branch 2 (false), Branch 6
        // Setup:
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        // The internal dictionary is empty by default, so COSName.IC will not be present.
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getInteriorColor_emptyCOSArray() throws Exception {
        // Scenario: The internal COSDictionary contains COSName.IC, but its value is an empty COSArray.
        // Covers branches: Branch 1, Branch 2 (true), Branch 3, Branch 4 (false), Branch 6
        // Setup:
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray emptyArray = new COSArray();
        float[] emptyFloats = {};
        emptyArray.setFloatArray(emptyFloats);
        dictionary.setItem(COSName.IC, emptyArray);
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getInteriorColor_COSArrayWithTwoElements() throws Exception {
        // Scenario: The internal COSDictionary contains COSName.IC with a COSArray having two float elements.
        // Covers branches: Branch 1, Branch 2 (true), Branch 3, Branch 4 (false), Branch 6
        // Setup:
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray twoElementArray = new COSArray();
        float[] twoFloats = {0.5f, 0.2f};
        twoElementArray.setFloatArray(twoFloats);
        dictionary.setItem(COSName.IC, twoElementArray);
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getInteriorColor_validCOSArrayThreeElements() throws Exception {
        // Scenario: The internal COSDictionary contains COSName.IC with a COSArray having exactly three float elements, representing a valid RGB color.
        // Covers branches: Branch 1, Branch 2 (true), Branch 3, Branch 4 (true), Branch 5, Branch 6
        // Setup:
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray colorArray = new COSArray();
        float[] threeFloats = {1.0f, 0.0f, 0.0f};
        colorArray.setFloatArray(threeFloats);
        dictionary.setItem(COSName.IC, colorArray);
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(1.0f, 0.0f, 0.0f), result);
    }

    @Test
    void getInteriorColor_validCOSArrayMoreThanThreeElements() throws Exception {
        // Scenario: The internal COSDictionary contains COSName.IC with a COSArray having more than three float elements; only the first three should be used for the color.
        // Covers branches: Branch 1, Branch 2 (true), Branch 3, Branch 4 (true), Branch 5, Branch 6
        // Setup:
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray colorArray = new COSArray();
        float[] fourFloats = {0.0f, 1.0f, 0.0f, 0.5f}; // Fourth element should be ignored
        colorArray.setFloatArray(fourFloats);
        dictionary.setItem(COSName.IC, colorArray);
        // Method calls:
        Color result = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Color(0.0f, 1.0f, 0.0f), result);
    }
}