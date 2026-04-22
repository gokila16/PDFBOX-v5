package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;

public class FDFAnnotationLine_setStartPointEndingStyle_Test {

    @Test
    void setStartPointEndingStyle_nullStyle_noExistingArray() throws Exception {
        // Scenario: Verifies that when style is null and no existing array is present, a new array is created with LE_NONE for both start and end point styles.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        String style = null;
        // Pre-condition check (assuming getCOSObject and getCOSArray are callable for test setup)
        Assertions.assertNull(instance.getCOSObject().getCOSArray(COSName.LE));
        // Method calls:
        instance.setStartPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_validStyle_noExistingArray() throws Exception {
        // Scenario: Verifies that when style is a valid string and no existing array is present, a new array is created with the given style for the start point and LE_NONE for the end point.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        String style = "Square";
        // Pre-condition check (assuming getCOSObject and getCOSArray are callable for test setup)
        Assertions.assertNull(instance.getCOSObject().getCOSArray(COSName.LE));
        // Method calls:
        instance.setStartPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals("Square", instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_nullStyle_existingArray() throws Exception {
        // Scenario: Verifies that when style is null and an existing array is present, the existing array's first element is updated to LE_NONE, and the second element remains unchanged.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        String style = null;
        // Pre-populate the array using allowed methods.
        // We cannot use COSArray.setName or create COSName from arbitrary strings directly in the test.
        // Instead, we use an existing COSName constant (COSName.LE) to populate the array.
        // The method under test will then update the first element.
        COSDictionary dictionary = instance.getCOSObject(); // Assumed implicitly allowed for test setup
        COSArray initialArray = new COSArray();
        initialArray.add((COSBase) COSName.LE); // Set initial start style to "LE"
        initialArray.add((COSBase) COSName.LE); // Set initial end style to "LE"
        dictionary.setItem(COSName.LE, initialArray); // Assumed implicitly allowed for test setup
        // Pre-condition check using public getters
        Assertions.assertEquals("LE", instance.getStartPointEndingStyle());
        Assertions.assertEquals("LE", instance.getEndPointEndingStyle());
        // Method calls:
        instance.setStartPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        Assertions.assertEquals("LE", instance.getEndPointEndingStyle()); // The second element should remain "LE"
    }

    @Test
    void setStartPointEndingStyle_validStyle_existingArray() throws Exception {
        // Scenario: Verifies that when style is a valid string and an existing array is present, the existing array's first element is updated to the given style, and the second element remains unchanged.
        // Covers branches: Branch 1 (false), Branch 2 (false)
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        String style = "Circle";
        // Pre-populate the array using allowed methods.
        // We cannot use COSArray.setName or create COSName from arbitrary strings directly in the test.
        // Instead, we use an existing COSName constant (COSName.LE) to populate the array.
        // The method under test will then update the first element.
        COSDictionary dictionary = instance.getCOSObject(); // Assumed implicitly allowed for test setup
        COSArray initialArray = new COSArray();
        initialArray.add((COSBase) COSName.LE); // Set initial start style to "LE"
        initialArray.add((COSBase) COSName.LE); // Set initial end style to "LE"
        dictionary.setItem(COSName.LE, initialArray); // Assumed implicitly allowed for test setup
        // Pre-condition check using public getters
        Assertions.assertEquals("LE", instance.getStartPointEndingStyle());
        Assertions.assertEquals("LE", instance.getEndPointEndingStyle());
        // Method calls:
        instance.setStartPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals("Circle", instance.getStartPointEndingStyle());
        Assertions.assertEquals("LE", instance.getEndPointEndingStyle()); // The second element should remain "LE"
    }
}