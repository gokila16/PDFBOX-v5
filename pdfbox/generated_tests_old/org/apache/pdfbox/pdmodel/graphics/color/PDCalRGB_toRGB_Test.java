package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class PDCalRGB_toRGB_Test {

    private PDCalRGB pdCalRGB;

    @BeforeEach
    void setUp() {
        pdCalRGB = new PDCalRGB() {
            @Override
            protected boolean isWhitePoint() {
                return true; // Simulate a white point scenario
            }

            @Override
            protected float[] convXYZtoRGB(float x, float y, float z) {
                // Simple conversion for testing purposes
                return new float[]{
                        x * 3.2406f + y * -1.5372f + z * -0.4986f,
                        x * -0.9689f + y * 1.8758f + z * 0.0415f,
                        x * 0.0557f + y * -0.2040f + z * 1.0570f
                };
            }
        };
    }

    @Test
    void testToRGB_ConvertsToRGB_WhenWhitePointIsTrue() {
        float[] inputValue = {0.5f, 0.5f, 0.5f}; // Example input value

        // Calculate expected output based on the conversion logic
        float x = inputValue[0];
        float y = inputValue[1];
        float z = inputValue[2];
        float[] expectedOutput = {
            x * 3.2406f + y * -1.5372f + z * -0.4986f,
            x * -0.9689f + y * 1.8758f + z * 0.0415f,
            x * 0.0557f + y * -0.2040f + z * 1.0570f
        };

        // Call the method under test
        float[] actualOutput = pdCalRGB.toRGB(inputValue);

        // Assert that the actual output matches the expected output
        assertArrayEquals(expectedOutput, actualOutput, 0.01f); // Allowing a small delta for floating point comparison
    }

    @Test
    void testToRGB_SkipsCalibration_WhenWhitePointIsFalse() {
        pdCalRGB = new PDCalRGB() {
            @Override
            protected boolean isWhitePoint() {
                return false; // Simulate a non-white point scenario
            }

            @Override
            protected float[] convXYZtoRGB(float x, float y, float z) {
                // Simple conversion for testing purposes
                return new float[]{
                        x, y, z // No transformation for non-white point
                };
            }
        };

        float[] inputValue = {0.5f, 0.5f, 0.5f}; // Example input value
        float[] expectedOutput = {0.5f, 0.5f, 0.5f}; // Expected output should be the same as input

        // Call the method under test
        float[] actualOutput = pdCalRGB.toRGB(inputValue);

        // Assert that the actual output matches the expected output
        assertArrayEquals(expectedOutput, actualOutput, 0.01f); // Allowing a small delta for floating point comparison
    }
}