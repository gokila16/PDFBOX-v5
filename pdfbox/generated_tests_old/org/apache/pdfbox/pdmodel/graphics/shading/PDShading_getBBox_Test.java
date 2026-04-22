package org.apache.pdfbox.pdmodel.graphics.shading;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDShading_getBBox_Test {

    private PDShadingType1 pdShading;

    @BeforeEach
    void setUp() {
        // Create a COSDictionary to pass to the PDShadingType1 constructor
        COSDictionary dictionary = new COSDictionary();
        pdShading = new PDShadingType1(dictionary); // Use the constructor that requires a COSDictionary
    }

    @Test
    void testGetBBox_ShouldReturnNotNull() {
        // Act: Call the method under test
        PDRectangle resultBoundingBox = pdShading.getBBox();

        // Assert: Verify that the returned bounding box is not null
        assertNotNull(resultBoundingBox, "Bounding box should not be null");
    }
}