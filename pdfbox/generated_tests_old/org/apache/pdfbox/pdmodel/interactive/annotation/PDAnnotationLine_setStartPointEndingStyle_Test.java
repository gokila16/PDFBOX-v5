package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDAnnotationLine_setStartPointEndingStyle_Test {

    private PDAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = new PDAnnotationLine();
    }

    @Test
    void testSetStartPointEndingStyle_WithValidStyle_ShouldSetStyleCorrectly() {
        // Arrange
        String expectedStyle = PDAnnotationLine.LE_CIRCLE; // Assuming LE_CIRCLE is a valid constant
        annotationLine.setStartPointEndingStyle(null); // Initialize with null to create the array

        // Act
        annotationLine.setStartPointEndingStyle(expectedStyle);

        // Assert
        COSArray actualArray = annotationLine.getCOSObject().getCOSArray(COSName.LE);
        assertEquals(expectedStyle, ((COSName) actualArray.get(0)).getName(), "The start point ending style should be set correctly.");
    }

    @Test
    void testSetStartPointEndingStyle_WithNullStyle_ShouldSetDefaultStyle() {
        // Arrange
        String expectedDefaultStyle = PDAnnotationLine.LE_NONE; // Assuming LE_NONE is the default constant
        annotationLine.setStartPointEndingStyle(null); // Initialize with null to create the array

        // Act
        annotationLine.setStartPointEndingStyle(null);

        // Assert
        COSArray actualArray = annotationLine.getCOSObject().getCOSArray(COSName.LE);
        assertEquals(expectedDefaultStyle, ((COSName) actualArray.get(0)).getName(), "The start point ending style should default to LE_NONE when null is provided.");
    }

    @Test
    void testSetStartPointEndingStyle_WithEmptyArray_ShouldCreateNewArray() {
        // Arrange
        String expectedStyle = PDAnnotationLine.LE_SQUARE; // Assuming LE_SQUARE is a valid constant
        annotationLine.setStartPointEndingStyle(null); // Initialize with null to create the array

        // Act
        annotationLine.setStartPointEndingStyle(expectedStyle);

        // Assert
        COSArray actualArray = annotationLine.getCOSObject().getCOSArray(COSName.LE);
        assertEquals(2, actualArray.size(), "The array should contain two elements after setting the style.");
        assertEquals(expectedStyle, ((COSName) actualArray.get(0)).getName(), "The first element should be the new style.");
        assertEquals(PDAnnotationLine.LE_NONE, ((COSName) actualArray.get(1)).getName(), "The second element should be the default style LE_NONE.");
    }
}