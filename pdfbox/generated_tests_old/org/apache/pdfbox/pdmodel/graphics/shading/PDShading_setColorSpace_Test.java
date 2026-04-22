package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace; // Assuming this is the correct import for PDColorSpace
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

class PDShading_setColorSpace_Test {

    private PDShading pdShading;
    private COSDictionary mockDictionary;

    @BeforeEach
    void setUp() {
        mockDictionary = new COSDictionary();
        pdShading = new PDShading(mockDictionary) {
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Provide a minimal implementation for the abstract method
            }
        };
    }

    @Test
    void testSetColorSpace_NullColorSpace() {
        // Act
        pdShading.setColorSpace(null);

        // Assert
        assertNull(mockDictionary.getItem(COSName.COLORSPACE));
    }
}