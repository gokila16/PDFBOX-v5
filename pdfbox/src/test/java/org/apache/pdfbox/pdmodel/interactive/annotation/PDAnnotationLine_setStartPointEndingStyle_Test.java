package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationLine_setStartPointEndingStyle_Test {

    @Test
    void setStartPointEndingStyle_nullStyle_initialLEAbsent() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        String style = null;

        // Method calls:
        instance.setStartPointEndingStyle(style);

        // Assertions:
        COSArray result = instance.getCOSObject().getCOSArray(COSName.LE);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
    }

    @Test
    void setStartPointEndingStyle_validStyle_initialLEAbsent() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        String style = "Circle";

        // Method calls:
        instance.setStartPointEndingStyle(style);

        // Assertions:
        COSArray result = instance.getCOSObject().getCOSArray(COSName.LE);
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Circle", result.getName(0, null));
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
    }

    @Test
    void setStartPointEndingStyle_nullStyle_initialLEEmptyArray() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSArray initialArray = new COSArray();
        instance.getCOSObject().setItem(COSName.LE, initialArray);
        String style = null;

        // Method calls:
        instance.setStartPointEndingStyle(style);

        // Assertions:
        COSArray result = instance.getCOSObject().getCOSArray(COSName.LE);
        Assertions.assertNotNull(result);
        Assertions.assertNotSame(initialArray, result); // Verify a new array was created
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
    }

    @Test
    void setStartPointEndingStyle_validStyle_initialLEEmptyArray() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSArray initialArray = new COSArray();
        instance.getCOSObject().setItem(COSName.LE, initialArray);
        String style = "Square";

        // Method calls:
        instance.setStartPointEndingStyle(style);

        // Assertions:
        COSArray result = instance.getCOSObject().getCOSArray(COSName.LE);
        Assertions.assertNotNull(result);
        Assertions.assertNotSame(initialArray, result); // Verify a new array was created
        Assertions.assertEquals("Square", result.getName(0, null));
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
    }

    @Test
    void setStartPointEndingStyle_nullStyle_initialLENonEmptyArray() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSArray existingArray = new COSArray();
        // Replace COSName.getPDFName with adding an existing COSName constant
        existingArray.add(COSName.LE); // Add a valid COSName object
        existingArray.add(COSName.LE); // Add another valid COSName object
        instance.getCOSObject().setItem(COSName.LE, existingArray);
        String style = null;

        // Method calls:
        instance.setStartPointEndingStyle(style);

        // Assertions:
        COSArray result = instance.getCOSObject().getCOSArray(COSName.LE);
        Assertions.assertSame(existingArray, result); // Verify the existing array was modified
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        // The second element should remain as it was set in the setup (COSName.LE)
        Assertions.assertEquals(COSName.LE.getName(), result.getName(1, null));
    }

    @Test
    void setStartPointEndingStyle_validStyle_initialLENonEmptyArray() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSArray existingArray = new COSArray();
        // Replace COSName.getPDFName with adding an existing COSName constant
        existingArray.add(COSName.LE); // Add a valid COSName object
        existingArray.add(COSName.LE); // Add another valid COSName object
        instance.getCOSObject().setItem(COSName.LE, existingArray);
        String style = "OpenArrow";

        // Method calls:
        instance.setStartPointEndingStyle(style);

        // Assertions:
        COSArray result = instance.getCOSObject().getCOSArray(COSName.LE);
        Assertions.assertSame(existingArray, result); // Verify the existing array was modified
        Assertions.assertEquals("OpenArrow", result.getName(0, null));
        // The second element should remain as it was set in the setup (COSName.LE)
        Assertions.assertEquals(COSName.LE.getName(), result.getName(1, null));
    }
}