package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PDColor_toCOSArray_Test {

    @Test
    void testToCOSArray_withComponents() {
        // Arrange
        float[] colorComponents = {0.5f, 0.75f, 1.0f};
        PDColorSpace colorSpace = new PDColorSpace(); // Assuming a default constructor is available
        PDColor pdColor = new PDColor(colorComponents, colorSpace);

        // Act
        COSArray resultArray = pdColor.toCOSArray();

        // Assert
        assertArrayEquals(colorComponents, resultArray.toFloatArray(), "The color components should match the expected values.");
        assertEquals(3, resultArray.size(), "The COS array should only contain the color components.");
    }

    @Test
    void testToCOSArray_withComponentsAndNoPatternName() {
        // Arrange
        float[] colorComponents = {0.2f, 0.4f, 0.6f};
        PDColorSpace colorSpace = new PDColorSpace(); // Assuming a default constructor is available
        PDColor pdColor = new PDColor(colorComponents, colorSpace);

        // Act
        COSArray resultArray = pdColor.toCOSArray();

        // Assert
        assertArrayEquals(colorComponents, resultArray.toFloatArray(), "The color components should match the expected values.");
        assertEquals(3, resultArray.size(), "The COS array should only contain the color components.");
    }
}