package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

class PDCalGray_toRGB_Test {

    // Mock class to simulate the behavior of the original class containing the toRGB method
    static class PDCalGray {
        private final Map<Float, float[]> map1 = new HashMap<>();
        private final boolean whitePoint;
        private final float gamma;

        public PDCalGray(boolean whitePoint, float gamma) {
            this.whitePoint = whitePoint;
            this.gamma = gamma;
        }

        public boolean isWhitePoint() {
            return whitePoint;
        }

        public float getGamma() {
            return gamma;
        }

        public float[] convXYZtoRGB(float x, float y, float z) {
            // Simplified conversion for testing purposes
            return new float[] { x, y, z };
        }

        public float[] toRGB(float[] value) {
            if (isWhitePoint()) {
                float a = value[0];
                float[] result = map1.get(a);
                if (result != null) {
                    return result.clone();
                }
                float gammaValue = getGamma();
                float powAG = (float) Math.pow(a, gammaValue);
                result = convXYZtoRGB(powAG, powAG, powAG);
                map1.put(a, result.clone());
                return result;
            } else {
                return new float[] { value[0], value[0], value[0] };
            }
        }
    }

    @Test
    void testToRGB_WhitePointScenario() {
        // Arrange
        PDCalGray pdCalGray = new PDCalGray(true, 2.2f);
        float[] inputGrayValue = { 0.5f }; // A mid-gray value

        // Act
        float[] rgbResult = pdCalGray.toRGB(inputGrayValue);

        // Calculate the expected value after gamma correction
        float expectedValue = (float) Math.pow(0.5f, 2.2f);
        assertArrayEquals(new float[] { expectedValue, expectedValue, expectedValue }, rgbResult, "The RGB result should match the expected value after gamma correction.");
    }

    @Test
    void testToRGB_NonWhitePointScenario() {
        // Arrange
        PDCalGray pdCalGray = new PDCalGray(false, 2.2f);
        float[] inputGrayValue = { 0.7f }; // A gray value

        // Act
        float[] rgbResult = pdCalGray.toRGB(inputGrayValue);

        // Assert
        assertArrayEquals(new float[] { 0.7f, 0.7f, 0.7f }, rgbResult, "The RGB result should be equal to the input gray value when not using white point.");
    }

    @Test
    void testToRGB_CachedValue() {
        // Arrange
        PDCalGray pdCalGray = new PDCalGray(true, 2.2f);
        float[] inputGrayValue = { 0.3f }; // A gray value

        // Act
        float[] firstCallResult = pdCalGray.toRGB(inputGrayValue);
        float[] secondCallResult = pdCalGray.toRGB(inputGrayValue);

        // Assert
        assertArrayEquals(firstCallResult, secondCallResult, "Subsequent calls with the same input should return the cached RGB value.");
    }
}