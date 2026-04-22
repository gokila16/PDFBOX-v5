package org.apache.pdfbox.pdmodel.graphics.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle; // Ensure this import is correct
import org.apache.pdfbox.pdmodel.PDDocument; // Import PDDocument for the constructor
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDFormXObject_setBBox_Test {

    private PDFormXObject pdFormXObject;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument to pass to the PDFormXObject constructor
        PDDocument document = new PDDocument();
        pdFormXObject = new PDFormXObject(document); // Use the correct constructor
    }

    @Test
    void testSetBBox_WithValidRectangle_ShouldSetBoundingBox() {
        // Arrange
        PDRectangle boundingBox = new PDRectangle(10, 20, 30, 40);

        // Act
        pdFormXObject.setBBox(boundingBox);

        // Assert
        COSArray expectedBBoxArray = boundingBox.getCOSArray();
        assertEquals(expectedBBoxArray, pdFormXObject.getCOSObject().getDictionaryObject(COSName.BBOX));
    }

    @Test
    void testSetBBox_WithNull_ShouldRemoveBoundingBox() {
        // Arrange
        PDRectangle boundingBox = new PDRectangle(10, 20, 30, 40);
        pdFormXObject.setBBox(boundingBox); // Set initial bounding box

        // Act
        pdFormXObject.setBBox(null);

        // Assert
        assertNull(pdFormXObject.getCOSObject().getDictionaryObject(COSName.BBOX));
    }
}