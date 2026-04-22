package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FDFAnnotationCircle_setInteriorColor_Test {

    private FDFAnnotationCircle annotationCircle;

    @BeforeEach
    void setUp() {
        annotationCircle = new FDFAnnotationCircle(); // Use a real instance instead of a mock
    }

    @Test
    void testSetInteriorColor_WithValidColor_ShouldSetColorCorrectly() {
        // Arrange
        Color interiorColor = new Color(255, 0, 0); // Red color
        annotationCircle.setInteriorColor(interiorColor);

        // Act
        COSArray actualCOSArray = annotationCircle.getCOSObject().getDictionaryObject(COSName.IC); // Assuming this method exists

        // Assert
        float[] expectedColorComponents = interiorColor.getRGBColorComponents(null);
        float[] actualColorComponents = actualCOSArray.toFloatArray();
        assertEquals(expectedColorComponents[0], actualColorComponents[0], "Red component should match.");
        assertEquals(expectedColorComponents[1], actualColorComponents[1], "Green component should match.");
        assertEquals(expectedColorComponents[2], actualColorComponents[2], "Blue component should match.");
    }

    @Test
    void testSetInteriorColor_WithNullColor_ShouldSetColorToNull() {
        // Act
        annotationCircle.setInteriorColor(null);

        // Assert
        COSArray actualCOSArray = annotationCircle.getCOSObject().getDictionaryObject(COSName.IC); // Assuming this method exists
        assertEquals(null, actualCOSArray, "The interior color should be set to null when the input color is null.");
    }
}