package org.apache.pdfbox.pdmodel.graphics.pattern;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDTilingPattern_setBBox_Test {

    private PDTilingPattern tilingPattern;

    @BeforeEach
    void setUp() {
        tilingPattern = new PDTilingPattern();
    }

    @Test
    void testSetBBox_NullBoundingBox_RemovesBBox() {
        // Arrange
        PDRectangle nullBoundingBox = null;

        // Act
        tilingPattern.setBBox(nullBoundingBox);

        // Assert
        assertNull(tilingPattern.getCOSObject().getItem(COSName.BBOX), "Bounding box should be removed when null is set.");
    }

    @Test
    void testSetBBox_ValidBoundingBox_SetsBBoxCorrectly() {
        // Arrange
        PDRectangle validBoundingBox = new PDRectangle(10, 20, 30, 40);

        // Act
        tilingPattern.setBBox(validBoundingBox);

        // Assert
        COSArray expectedBBoxArray = validBoundingBox.getCOSArray();
        COSArray actualBBoxArray = (COSArray) tilingPattern.getCOSObject().getItem(COSName.BBOX);
        assertEquals(expectedBBoxArray, actualBBoxArray, "Bounding box should be set correctly.");
    }
}