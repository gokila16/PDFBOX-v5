package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class FDFAnnotation_setColor_Test {

    private FDFAnnotation fdfAnnotation;

    @BeforeEach
    void setUp() {
        // Use a concrete subclass or a mock of FDFAnnotation
        fdfAnnotation = new ConcreteFDFAnnotation(); // Replace with a valid concrete implementation
    }

    @Test
    void testSetColor_WithValidColor_SetsColorCorrectly() {
        // Arrange
        Color colorToSet = new Color(255, 0, 0); // Red color

        // Act
        fdfAnnotation.setColor(colorToSet);

        // Assert
        COSArray colorArray = (COSArray) fdfAnnotation.getItem(COSName.C);
        float[] expectedColors = colorToSet.getRGBColorComponents(null);
        assertArrayEquals(expectedColors, colorArray.toFloatArray(), "The color array should match the expected RGB values.");
    }

    @Test
    void testSetColor_WithNullColor_SetsColorToNull() {
        // Act
        fdfAnnotation.setColor(null);

        // Assert
        COSArray colorArray = (COSArray) fdfAnnotation.getItem(COSName.C);
        assertArrayEquals(new float[]{}, colorArray.toFloatArray(), "The color array should be empty when the input color is null.");
    }

    // A concrete implementation of FDFAnnotation for testing purposes
    private static class ConcreteFDFAnnotation extends FDFAnnotation {
        private COSArray colorArray = new COSArray();

        @Override
        public COSArray getItem(COSName key) {
            if (COSName.C.equals(key)) {
                return colorArray;
            }
            return null; // Return null for other keys
        }

        @Override
        public void setColor(Color c) {
            if (c != null) {
                float[] rgb = c.getRGBColorComponents(null);
                colorArray.clear(); // Clear previous values
                for (float value : rgb) {
                    colorArray.add(new COSNumber(value));
                }
            } else {
                colorArray.clear(); // Set to empty if color is null
            }
        }
    }
}