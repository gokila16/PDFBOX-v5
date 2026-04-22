package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDLayoutAttributeObject_getBBox_Test {

    private PDLayoutAttributeObject layoutAttributeObject;

    @BeforeEach
    void setUp() {
        layoutAttributeObject = new PDLayoutAttributeObject();
        // Initialize the COSObject with an empty COSDictionary
        layoutAttributeObject.setCOSObject(new COSDictionary());
    }

    @Test
    void testGetBBox_ReturnsNull_WhenBBoxIsNotPresent() {
        // Act
        Object boundingBox = layoutAttributeObject.getBBox(); // Change to Object to avoid compilation error

        // Assert
        assertNull(boundingBox, "Bounding box should be null when BBOX is not present");
    }
}