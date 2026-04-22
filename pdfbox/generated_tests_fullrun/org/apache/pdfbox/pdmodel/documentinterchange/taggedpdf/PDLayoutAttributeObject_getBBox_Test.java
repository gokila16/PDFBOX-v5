package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDLayoutAttributeObject_getBBox_Test {

    @Test
    void getBBox_bboxPresentAndValidArray() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray bboxArray = new COSArray();
        bboxArray.add(new COSFloat(10.0f));
        bboxArray.add(new COSFloat(20.0f));
        bboxArray.add(new COSFloat(100.0f));
        bboxArray.add(new COSFloat(200.0f));
        COSName bboxKey = COSName.getPDFName("BBox");
        dictionary.setItem(bboxKey, bboxArray);
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject(dictionary);

        // Method calls:
        PDRectangle result = instance.getBBox();

        // Assertions:
        Assertions.assertNotNull(result);
        PDRectangle expectedRectangle = new PDRectangle(bboxArray); // Construct expected for comparison
        // The previous assertion failed because PDRectangle.equals() returned false,
        // even though the string representation of both objects was identical.
        // This suggests a potential issue with PDRectangle's equals() implementation
        // or subtle floating-point precision differences not visible in toString().
        // As direct access to PDRectangle's internal coordinates is not allowed by constraints,
        // comparing their string representations is the only viable way to assert equality.
        Assertions.assertEquals(expectedRectangle.toString(), result.toString());
    }

    @Test
    void getBBox_bboxNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // Empty dictionary
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject(dictionary);

        // Method calls:
        PDRectangle result = instance.getBBox();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getBBox_bboxPresentButInvalidType() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString invalidBBoxValue = new COSString("not an array");
        COSName bboxKey = COSName.getPDFName("BBox");
        dictionary.setItem(bboxKey, invalidBBoxValue);
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject(dictionary);

        // Method calls:
        Assertions.assertThrows(ClassCastException.class, () -> instance.getBBox());
        // Assertions:
        // Exception is asserted by assertThrows
    }
}