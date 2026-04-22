package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDLayoutAttributeObject_setBBox_Test {

    private PDLayoutAttributeObject layoutAttributeObject;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        mockCOSDictionary = mock(COSDictionary.class);
        layoutAttributeObject = new PDLayoutAttributeObject(mockCOSDictionary);
    }

    @Test
    void testSetBBox_ValidBoundingBox() {
        // Arrange
        PDRectangle boundingBox = new PDRectangle(10, 20, 30, 40);
        
        // Act
        layoutAttributeObject.setBBox(boundingBox);

        // Assert
        verify(mockCOSDictionary).setItem("BBOX", boundingBox.getCOSObject());
    }

    @Test
    void testSetBBox_NullBoundingBox() {
        // Arrange
        PDRectangle boundingBox = null;

        // Act
        layoutAttributeObject.setBBox(boundingBox);

        // Assert
        verify(mockCOSDictionary).setItem("BBOX", null);
    }
}