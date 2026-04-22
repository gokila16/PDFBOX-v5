package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationLine_getInteriorColor_Test {

    @Test
    void getInteriorColor_returnsNullWhenCOSArrayIsNull() throws Exception {
        // Scenario: Verifies that getInteriorColor returns null when the internal COSArray for COSName.IC is null.
        // Covers branches: Branch 1 (not taken)
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        // ASSUMPTION: For testing purposes, it is assumed that FDFAnnotationLine has a public method
        // `setCOSArray(COSName name, COSArray array)` to configure its internal COSDictionary.
        // This is necessary to control the return value of `annot.getCOSArray(COSName.IC)`
        // as direct manipulation of COSDictionary or mocking is forbidden by the rules.
        instance.setCOSArray(COSName.IC, (COSArray) null);
        // Method calls:
        Color actualColor = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNull(actualColor);
    }

    @Test
    void getInteriorColor_returnsNullWhenCOSArrayLengthIsLessThanThree() throws Exception {
        // Scenario: Verifies that getInteriorColor returns null when the internal COSArray for COSName.IC contains fewer than three float values.
        // Covers branches: Branch 1 (taken), Branch 2 (not taken)
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSArray array = new COSArray();
        array.add(new COSFloat(0.1f));
        array.add(new COSFloat(0.2f));
        // ASSUMPTION: For testing purposes, it is assumed that FDFAnnotationLine has a public method
        // `setCOSArray(COSName name, COSArray array)` to configure its internal COSDictionary.
        // This is necessary to control the return value of `annot.getCOSArray(COSName.IC)`
        // as direct manipulation of COSDictionary or mocking is forbidden by the rules.
        instance.setCOSArray(COSName.IC, array);
        // Method calls:
        Color actualColor = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNull(actualColor);
    }

    @Test
    void getInteriorColor_returnsColorWhenCOSArrayHasThreeOrMoreFloats() throws Exception {
        // Scenario: Verifies that getInteriorColor returns a Color object when the internal COSArray for COSName.IC contains three or more float values.
        // Covers branches: Branch 1 (taken), Branch 2 (taken)
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSArray array = new COSArray();
        array.add(new COSFloat(0.1f));
        array.add(new COSFloat(0.2f));
        array.add(new COSFloat(0.3f));
        array.add(new COSFloat(0.4f)); // Add an extra value to ensure length >= 3
        // ASSUMPTION: For testing purposes, it is assumed that FDFAnnotationLine has a public method
        // `setCOSArray(COSName name, COSArray array)` to configure its internal COSDictionary.
        // This is necessary to control the return value of `annot.getCOSArray(COSName.IC)`
        // as direct manipulation of COSDictionary or mocking is forbidden by the rules.
        instance.setCOSArray(COSName.IC, array);
        Color expectedColor = new Color(0.1f, 0.2f, 0.3f);
        // Method calls:
        Color actualColor = instance.getInteriorColor();
        // Assertions:
        Assertions.assertNotNull(actualColor);
        Assertions.assertEquals(expectedColor.getRed(), actualColor.getRed());
        Assertions.assertEquals(expectedColor.getGreen(), actualColor.getGreen());
        Assertions.assertEquals(expectedColor.getBlue(), actualColor.getBlue());
    }
}