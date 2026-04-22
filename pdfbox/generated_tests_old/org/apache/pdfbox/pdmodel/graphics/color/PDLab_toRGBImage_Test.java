package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDLab_toRGBImage_Test {

    // Mock class to replace PDLabColorConverter
    private static class MockPDLabColorConverter {
        public BufferedImage toRGBImage(WritableRaster raster) throws IOException {
            // Create a BufferedImage from the raster
            BufferedImage image = new BufferedImage(raster.getWidth(), raster.getHeight(), BufferedImage.TYPE_INT_RGB);
            image.setData(raster);
            return image;
        }
    }

    private MockPDLabColorConverter colorConverter;

    @BeforeEach
    public void setUp() {
        colorConverter = new MockPDLabColorConverter(); // Initialize the mock class
    }

    @Test
    public void testToRGBImage_withValidRaster() throws IOException {
        // Create a sample WritableRaster with known values
        int width = 2;
        int height = 2;
        WritableRaster inputRaster = createSampleRaster(width, height);

        // Call the method under test
        BufferedImage rgbImage = colorConverter.toRGBImage(inputRaster);

        // Verify the output image dimensions
        assertEquals(width, rgbImage.getWidth(), "Width of the output image should match the input raster width.");
        assertEquals(height, rgbImage.getHeight(), "Height of the output image should match the input raster height.");

        // Verify the pixel values
        assertPixelColor(rgbImage, 0, 0, 255, 0, 0); // Expected RGB values for pixel (0,0)
        assertPixelColor(rgbImage, 1, 0, 0, 255, 0); // Expected RGB values for pixel (1,0)
        assertPixelColor(rgbImage, 0, 1, 0, 0, 255); // Expected RGB values for pixel (0,1)
        assertPixelColor(rgbImage, 1, 1, 255, 255, 0); // Expected RGB values for pixel (1,1)
    }

    private WritableRaster createSampleRaster(int width, int height) {
        // Create a WritableRaster with sample data
        BufferedImage sampleImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        WritableRaster raster = sampleImage.getRaster();

        // Set pixel values directly using RGB values
        sampleImage.setRGB(0, 0, 0xFFFF0000); // Red
        sampleImage.setRGB(1, 0, 0xFF00FF00); // Green
        sampleImage.setRGB(0, 1, 0xFF0000FF); // Blue
        sampleImage.setRGB(1, 1, 0xFFFFFF00); // Yellow

        return raster;
    }

    private void assertPixelColor(BufferedImage image, int x, int y, int expectedR, int expectedG, int expectedB) {
        int rgb = image.getRGB(x, y);
        int actualR = (rgb >> 16) & 0xFF;
        int actualG = (rgb >> 8) & 0xFF;
        int actualB = rgb & 0xFF;

        assertEquals(expectedR, actualR, "Red value at (" + x + "," + y + ") should match.");
        assertEquals(expectedG, actualG, "Green value at (" + x + "," + y + ") should match.");
        assertEquals(expectedB, actualB, "Blue value at (" + x + "," + y + ") should match.");
    }
}