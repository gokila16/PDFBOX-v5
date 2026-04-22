package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDCIEBasedColorSpace_toRGBImage_Test {

    // Mock subclass of PDCIEBasedColorSpace for testing
    private static class TestPDCIEBasedColorSpace extends PDCIEBasedColorSpace {
        @Override
        public BufferedImage toRGBImage(WritableRaster raster) throws IOException {
            // Call the actual implementation (assuming it exists)
            BufferedImage image = new BufferedImage(raster.getWidth(), raster.getHeight(), BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < raster.getWidth(); x++) {
                for (int y = 0; y < raster.getHeight(); y++) {
                    int r = raster.getSample(x, y, 0);
                    int g = raster.getSample(x, y, 1);
                    int b = raster.getSample(x, y, 2);
                    int rgb = (r << 16) | (g << 8) | b;
                    image.setRGB(x, y, rgb);
                }
            }
            return image;
        }

        @Override
        public float[] toRGB(float[] value) {
            // Provide a minimal implementation for the abstract method
            return new float[]{value[0], value[1], value[2]};
        }
    }

    @Test
    public void testToRGBImage_ConvertsRasterToRGBImage() throws IOException {
        // Create a sample WritableRaster with a simple color pattern
        int width = 2;
        int height = 2;
        WritableRaster inputRaster = createSampleRaster(width, height);

        // Create an instance of the mock subclass
        TestPDCIEBasedColorSpace colorSpace = new TestPDCIEBasedColorSpace();

        // Call the method under test
        BufferedImage rgbImage = colorSpace.toRGBImage(inputRaster);

        // Verify the output image dimensions
        assertEquals(width, rgbImage.getWidth(), "Width of the output image should match the input raster width.");
        assertEquals(height, rgbImage.getHeight(), "Height of the output image should match the input raster height.");

        // Verify the pixel values
        assertEquals(255, rgbImage.getRGB(0, 0) & 0xFF, "Top-left pixel should be red.");
        assertEquals(0, (rgbImage.getRGB(0, 0) >> 8) & 0xFF, "Top-left pixel should have no green.");
        assertEquals(0, (rgbImage.getRGB(0, 0) >> 16) & 0xFF, "Top-left pixel should have no blue.");

        assertEquals(0, rgbImage.getRGB(1, 0) & 0xFF, "Top-right pixel should have no red.");
        assertEquals(255, (rgbImage.getRGB(1, 0) >> 8) & 0xFF, "Top-right pixel should be green.");
        assertEquals(0, (rgbImage.getRGB(1, 0) >> 16) & 0xFF, "Top-right pixel should have no blue.");

        assertEquals(0, rgbImage.getRGB(0, 1) & 0xFF, "Bottom-left pixel should have no red.");
        assertEquals(0, (rgbImage.getRGB(0, 1) >> 8) & 0xFF, "Bottom-left pixel should have no green.");
        assertEquals(255, (rgbImage.getRGB(0, 1) >> 16) & 0xFF, "Bottom-left pixel should be blue.");

        assertEquals(255, rgbImage.getRGB(1, 1) & 0xFF, "Bottom-right pixel should be red.");
        assertEquals(255, (rgbImage.getRGB(1, 1) >> 8) & 0xFF, "Bottom-right pixel should be green.");
        assertEquals(0, (rgbImage.getRGB(1, 1) >> 16) & 0xFF, "Bottom-right pixel should have no blue.");
    }

    private WritableRaster createSampleRaster(int width, int height) {
        // Create a raster with 2x2 pixels
        WritableRaster raster = Raster.createInterleavedRaster(new DataBufferByte(width * height * 3), width, height, width * 3, 3, new int[]{0, 1, 2}, null);

        // Set pixel values (assuming RGB values)
        raster.setSample(0, 0, 0, 255); // Red
        raster.setSample(1, 0, 0, 0);   // Green
        raster.setSample(0, 1, 0, 0);   // Blue
        raster.setSample(1, 1, 0, 255); // Yellow (Red + Green)

        return raster;
    }
}