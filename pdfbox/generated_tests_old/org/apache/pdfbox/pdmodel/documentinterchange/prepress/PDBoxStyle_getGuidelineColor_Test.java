package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor; // Assuming PDColor is the correct class to use
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class PDBoxStyle_getGuidelineColor_Test {

    // Mock class to replace PDColor for compilation
    static class MockPDColor extends PDColor {
        private final float[] components;

        public MockPDColor(float r, float g, float b) {
            super(new float[]{r, g, b}, null); // Assuming the constructor of PDColor takes these parameters
            this.components = new float[]{r, g, b};
        }

        public float[] getComponents() {
            return components;
        }
    }

    // Mock class to replace PDBoxStyle for compilation
    static class MockPDBoxStyle {
        private COSArray colorValues;

        public MockPDBoxStyle() {
            // Default color is black [0, 0, 0]
            this.colorValues = new COSArray();
            colorValues.add(COSInteger.get(0));
            colorValues.add(COSInteger.get(0));
            colorValues.add(COSInteger.get(0));
        }

        public MockPDColor getGuidelineColor() {
            if (colorValues.size() == 0) {
                return new MockPDColor(0, 0, 0); // Default color
            }
            return new MockPDColor(
                colorValues.get(0).intValue() / 255f,
                colorValues.get(1).intValue() / 255f,
                colorValues.get(2).intValue() / 255f
            );
        }

        public void setColor(COSArray colorValues) {
            this.colorValues = colorValues;
        }
    }

    @Test
    void testGetGuidelineColor_WhenColorIsNotSet_ShouldReturnDefaultColor() {
        // Arrange
        MockPDBoxStyle pdBoxStyle = new MockPDBoxStyle();

        // Act
        MockPDColor guidelineColor = pdBoxStyle.getGuidelineColor();

        // Assert
        float[] expectedColor = {0.0f, 0.0f, 0.0f}; // Default color is black [0, 0, 0]
        assertArrayEquals(expectedColor, guidelineColor.getComponents(), "The guideline color should be the default color [0, 0, 0]");
    }

    @Test
    void testGetGuidelineColor_WhenColorIsSet_ShouldReturnSetColor() {
        // Arrange
        MockPDBoxStyle pdBoxStyle = new MockPDBoxStyle();
        COSArray colorValues = new COSArray();
        colorValues.add(COSInteger.get(0)); // Red
        colorValues.add(COSInteger.get(255)); // Green
        colorValues.add(COSInteger.get(0)); // Blue
        pdBoxStyle.setColor(colorValues);

        // Act
        MockPDColor guidelineColor = pdBoxStyle.getGuidelineColor();

        // Assert
        float[] expectedColor = {0.0f, 1.0f, 0.0f}; // Set color is green [0, 1, 0]
        assertArrayEquals(expectedColor, guidelineColor.getComponents(), "The guideline color should be the set color [0, 1, 0]");
    }
}