package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDFontDescriptor_getFontBoundingBox_Test {

    private PDFontDescriptor fontDescriptor;

    @BeforeEach
    void setUp() {
        fontDescriptor = new PDFontDescriptor();
    }

    @Test
    void testGetFontBoundingBox_WhenBoundingBoxExists() {
        // Arrange
        COSArray boundingBoxArray = new COSArray();
        boundingBoxArray.add(new COSFloat(0)); // xMin
        boundingBoxArray.add(new COSFloat(0)); // yMin
        boundingBoxArray.add(new COSFloat(100)); // xMax
        boundingBoxArray.add(new COSFloat(200)); // yMax

        // Assuming there's a method to set the bounding box in the font descriptor
        fontDescriptor.getCOSObject().setItem(COSName.FONT_BBOX, boundingBoxArray);

        // Act
        PDRectangle boundingBox = fontDescriptor.getFontBoundingBox();

        // Assert
        assertEquals(0, boundingBox.getLowerLeftX(), "The xMin value should be 0");
        assertEquals(0, boundingBox.getLowerLeftY(), "The yMin value should be 0");
        assertEquals(100, boundingBox.getUpperRightX(), "The xMax value should be 100");
        assertEquals(200, boundingBox.getUpperRightY(), "The yMax value should be 200");
    }

    @Test
    void testGetFontBoundingBox_WhenBoundingBoxDoesNotExist() {
        // Arrange
        fontDescriptor.getCOSObject().setItem(COSName.FONT_BBOX, null);

        // Act
        PDRectangle boundingBox = fontDescriptor.getFontBoundingBox();

        // Assert
        assertNull(boundingBox, "The bounding box should be null when FONT_BBOX does not exist");
    }
}