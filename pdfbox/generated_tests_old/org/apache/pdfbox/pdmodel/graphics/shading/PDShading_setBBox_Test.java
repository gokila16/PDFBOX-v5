package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType1; // Use a concrete subclass
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDShading_setBBox_Test {

    private PDShadingType1 pdShading; // Use a concrete subclass

    @BeforeEach
    void setUp() {
        // Create a COSDictionary to pass to the PDShadingType1 constructor
        COSDictionary cosDictionary = new COSDictionary();
        pdShading = new PDShadingType1(cosDictionary); // Instantiate the concrete subclass with a COSDictionary
    }

    @Test
    void testSetBBox_ValidBoundingBox() {
        // Arrange
        PDRectangle validBoundingBox = new PDRectangle(10, 20, 30, 40);

        // Act
        pdShading.setBBox(validBoundingBox);

        // Assert
        COSArray expectedBBoxArray = validBoundingBox.getCOSArray();
        COSArray actualBBoxArray = (COSArray) pdShading.getDictionary().getItem(COSName.BBOX);
        assertArrayEquals(expectedBBoxArray.toFloatArray(), actualBBoxArray.toFloatArray(), "The BBox should be set correctly.");
    }

    @Test
    void testSetBBox_NullBoundingBox() {
        // Arrange
        pdShading.setBBox(new PDRectangle(10, 20, 30, 40)); // Set a valid bbox first

        // Act
        pdShading.setBBox(null);

        // Assert
        assertNull(pdShading.getDictionary().getItem(COSName.BBOX), "The BBox should be removed when set to null.");
    }
}