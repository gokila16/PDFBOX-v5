package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.awt.image.Raster; // Importing Raster class
import java.awt.image.DataBufferInt; // Importing DataBufferInt class
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDIndexed_toRGBImage_Test {

    @Test
    public void testToRGBImage_ConvertsIndexedRasterToRGBImage() throws IOException {
        // Create a sample indexed raster with a width and height of 2
        int width = 2;
        int height = 2;
        WritableRaster indexedRaster = createIndexedRaster(width, height, new int[]{0, 1, 1, 0});

        // Create an instance of the class containing the toRGBImage method
        PDIndexed pdIndexed = new PDIndexed();
        
        // Call the method under test
        BufferedImage rgbImage = pdIndexed.toRGBImage(indexedRaster);

        // Verify the pixel colors in the resulting RGB image
        assertEquals(255, rgbImage.getRGB(0, 0) >> 16 & 0xFF); // Red
        assertEquals(0, rgbImage.getRGB(0, 0) >> 8 & 0xFF);  // Green
        assertEquals(0, rgbImage.getRGB(0, 0) & 0xFF);       // Blue

        assertEquals(0, rgbImage.getRGB(1, 0) >> 16 & 0xFF); // Red
        assertEquals(255, rgbImage.getRGB(1, 0) >> 8 & 0xFF); // Green
        assertEquals(0, rgbImage.getRGB(1, 0) & 0xFF);       // Blue

        assertEquals(0, rgbImage.getRGB(0, 1) >> 16 & 0xFF); // Red
        assertEquals(255, rgbImage.getRGB(0, 1) >> 8 & 0xFF); // Green
        assertEquals(0, rgbImage.getRGB(0, 1) & 0xFF);       // Blue

        assertEquals(255, rgbImage.getRGB(1, 1) >> 16 & 0xFF); // Red
        assertEquals(0, rgbImage.getRGB(1, 1) >> 8 & 0xFF);  // Green
        assertEquals(0, rgbImage.getRGB(1, 1) & 0xFF);       // Blue
    }

    private WritableRaster createIndexedRaster(int width, int height, int[] pixelData) {
        // Create a raster with the specified width and height
        return Raster.createInterleavedRaster(new DataBufferInt(pixelData, pixelData.length), width, height, width, null);
    }
}