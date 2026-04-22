package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationText; // Use a concrete subclass
import org.apache.pdfbox.pdmodel.common.PDRectangle; // Ensure this class is imported
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDAnnotation_getRectangle_Test {

    private PDAnnotationText annotation; // Use a concrete subclass

    @BeforeEach
    void setUp() {
        annotation = new PDAnnotationText(); // Instantiate the concrete subclass
    }

    @Test
    void testGetRectangle_ValidRectangleArray_ReturnsPDRectangle() {
        // Arrange: Create a valid rectangle array
        COSArray validRectArray = new COSArray();
        validRectArray.add(new COSFloat(10)); // x
        validRectArray.add(new COSFloat(20)); // y
        validRectArray.add(new COSFloat(30)); // width
        validRectArray.add(new COSFloat(40)); // height

        // Set the rectangle array in the annotation's dictionary
        annotation.getCOSObject().setItem(COSName.RECT, validRectArray); // Use getCOSObject()

        // Act: Call the method under test
        PDRectangle resultRectangle = annotation.getRectangle();

        // Assert: Verify that the returned PDRectangle has the expected values
        assertEquals(10, resultRectangle.getLowerLeftX(), 0.001);
        assertEquals(20, resultRectangle.getLowerLeftY(), 0.001);
        assertEquals(30, resultRectangle.getWidth(), 0.001);
        assertEquals(40, resultRectangle.getHeight(), 0.001);
    }

    @Test
    void testGetRectangle_InvalidRectangleArray_ReturnsNull() {
        // Arrange: Create an invalid rectangle array (not of size 4)
        COSArray invalidRectArray = new COSArray();
        invalidRectArray.add(new COSFloat(10)); // x
        invalidRectArray.add(new COSFloat(20)); // y

        // Set the invalid rectangle array in the annotation's dictionary
        annotation.getCOSObject().setItem(COSName.RECT, invalidRectArray); // Use getCOSObject()

        // Act: Call the method under test
        PDRectangle resultRectangle = annotation.getRectangle();

        // Assert: Verify that the result is null
        assertNull(resultRectangle);
    }

    @Test
    void testGetRectangle_NullRectangleArray_ReturnsNull() {
        // Arrange: Do not set any rectangle array

        // Act: Call the method under test
        PDRectangle resultRectangle = annotation.getRectangle();

        // Assert: Verify that the result is null
        assertNull(resultRectangle);
    }
}