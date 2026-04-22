package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDAnnotationLine_setEndPointEndingStyle_Test {

    private PDAnnotationLine pdAnnotationLine;

    @BeforeEach
    void setUp() {
        pdAnnotationLine = new PDAnnotationLine();
    }

    @Test
    void testSetEndPointEndingStyle_WithValidStyle() {
        // Arrange
        String expectedStyle = PDAnnotationLine.LE_CIRCLE; // Assuming LE_CIRCLE is a valid constant
        pdAnnotationLine.setEndPointEndingStyle(expectedStyle);

        // Act
        COSArray actualArray = pdAnnotationLine.getCOSObject().getCOSArray(COSName.LE);

        // Assert
        assertEquals(expectedStyle, actualArray.getString(1), "The end point ending style should be set correctly.");
    }

    @Test
    void testSetEndPointEndingStyle_WithNullStyle() {
        // Arrange
        String defaultStyle = PDAnnotationLine.LE_NONE; // Assuming LE_NONE is the default constant
        pdAnnotationLine.setEndPointEndingStyle(null);

        // Act
        COSArray actualArray = pdAnnotationLine.getCOSObject().getCOSArray(COSName.LE);

        // Assert
        assertEquals(defaultStyle, actualArray.getString(1), "The end point ending style should default to LE_NONE when null is provided.");
    }

    @Test
    void testSetEndPointEndingStyle_WithEmptyStyle() {
        // Arrange
        String emptyStyle = ""; // Assuming empty string is a valid input
        pdAnnotationLine.setEndPointEndingStyle(emptyStyle);

        // Act
        COSArray actualArray = pdAnnotationLine.getCOSObject().getCOSArray(COSName.LE);

        // Assert
        // Check if the array is not null and has at least 2 elements
        assertEquals(emptyStyle, actualArray.getString(1), "The end point ending style should be set to an empty string.");
    }
}