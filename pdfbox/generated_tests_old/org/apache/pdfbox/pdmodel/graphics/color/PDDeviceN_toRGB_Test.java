package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;

public class PDDeviceN_toRGB_Test {

    @Test
    public void testToRGBWithAttributes() throws IOException {
        // Arrange
        PDDeviceN deviceN = new PDDeviceN();
        float[] inputColor = {0.5f, 0.5f, 0.5f}; // Example input color
        
        // Create a PDDeviceNAttributes instance and set it
        PDDeviceNAttributes attributes = new PDDeviceNAttributes(); // Assuming this constructor exists
        deviceN.setAttributes(attributes); // Set the attributes correctly

        // Act
        float[] rgbColor = deviceN.toRGB(inputColor);

        // Assert
        float[] expectedRGBColor = {128.0f, 128.0f, 128.0f}; // Replace with expected RGB values
        assertArrayEquals(expectedRGBColor, rgbColor, 0.01f, "The RGB color conversion is incorrect with attributes.");
    }

    @Test
    public void testToRGBWithTintTransform() throws IOException {
        // Arrange
        PDDeviceN deviceN = new PDDeviceN();
        float[] inputColor = {0.2f, 0.4f, 0.6f}; // Example input color
        // Set attributes to null to use tint transform
        deviceN.setAttributes(null);

        // Act
        float[] rgbColor = deviceN.toRGB(inputColor);

        // Assert
        float[] expectedRGBColor = {51.0f, 102.0f, 153.0f}; // Replace with expected RGB values
        assertArrayEquals(expectedRGBColor, rgbColor, 0.01f, "The RGB color conversion is incorrect without attributes.");
    }

    @Test
    public void testToRGBWithNullInput() {
        // Arrange
        PDDeviceN deviceN = new PDDeviceN();

        // Act & Assert
        assertThrows(IOException.class, () -> {
            deviceN.toRGB(null);
        }, "Expected to throw IOException when input color is null.");
    }
}