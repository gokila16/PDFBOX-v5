package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;

public class PDDeviceCMYK_toRGB_Test {

    private static final float DELTA = 0.0001f; // Allowable delta for floating-point comparison

    @Test
    public void testToRGB_ValidCMYKValues() throws IOException {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        float[] cmykValues = {0.0f, 0.0f, 0.0f, 0.0f}; // Black
        float[] expectedRGBValues = {1.0f, 1.0f, 1.0f}; // Expected RGB for white (not black)

        // Act
        float[] actualRGBValues = deviceCMYK.toRGB(cmykValues);

        // Assert
        assertArrayEquals(expectedRGBValues, actualRGBValues, DELTA, "The RGB values for white should be [1.0, 1.0, 1.0]");
    }

    @Test
    public void testToRGB_ValidCMYKValuesForRed() throws IOException {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        float[] cmykValues = {0.0f, 1.0f, 1.0f, 0.0f}; // Red
        float[] expectedRGBValues = {1.0f, 0.0f, 0.0f}; // Expected RGB for red

        // Act
        float[] actualRGBValues = deviceCMYK.toRGB(cmykValues);

        // Assert
        assertArrayEquals(expectedRGBValues, actualRGBValues, DELTA, "The RGB values for red should be [1.0, 0.0, 0.0]");
    }

    @Test
    public void testToRGB_ValidCMYKValuesForGreen() throws IOException {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        float[] cmykValues = {1.0f, 0.0f, 1.0f, 0.0f}; // Green
        float[] expectedRGBValues = {0.0f, 1.0f, 0.0f}; // Expected RGB for green

        // Act
        float[] actualRGBValues = deviceCMYK.toRGB(cmykValues);

        // Assert
        assertArrayEquals(expectedRGBValues, actualRGBValues, DELTA, "The RGB values for green should be [0.0, 1.0, 0.0]");
    }

    @Test
    public void testToRGB_ValidCMYKValuesForBlue() throws IOException {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        float[] cmykValues = {1.0f, 1.0f, 0.0f, 0.0f}; // Blue
        float[] expectedRGBValues = {0.0f, 0.0f, 1.0f}; // Expected RGB for blue

        // Act
        float[] actualRGBValues = deviceCMYK.toRGB(cmykValues);

        // Assert
        assertArrayEquals(expectedRGBValues, actualRGBValues, DELTA, "The RGB values for blue should be [0.0, 0.0, 1.0]");
    }

    @Test
    public void testToRGB_InvalidCMYKValues() {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        float[] invalidCMYKValues = {1.5f, -0.1f, 0.0f, 0.0f}; // Invalid values

        // Act & Assert
        assertThrows(IOException.class, () -> {
            deviceCMYK.toRGB(invalidCMYKValues);
        }, "Expected to throw IOException for invalid CMYK values");
    }
}