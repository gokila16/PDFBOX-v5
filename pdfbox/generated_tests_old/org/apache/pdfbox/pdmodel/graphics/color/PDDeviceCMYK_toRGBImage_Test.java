package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.image.DataBufferInt; // Importing DataBufferInt class
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDDeviceCMYK_toRGBImage_Test {

    @Test
    public void testToRGBImage_ConvertsCMYKToRGB() throws IOException {
        // Arrange: Create a WritableRaster representing a CMYK color
        int width = 2;
        int height = 2;
        WritableRaster cmykRaster = createCMYKRaster(width, height);

        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();

        // Act: Convert the CMYK raster to an RGB image
        BufferedImage rgbImage = deviceCMYK.toRGBImage(cmykRaster);

        // Assert: Verify the RGB values of the resulting image
        assertEquals(new Color(255, 0, 0).getRGB(), rgbImage.getRGB(0, 0), "Top-left pixel should be red");
        assertEquals(new Color(0, 255, 0).getRGB(), rgbImage.getRGB(1, 0), "Top-right pixel should be green");
        assertEquals(new Color(0, 0, 255).getRGB(), rgbImage.getRGB(0, 1), "Bottom-left pixel should be blue");
        assertEquals(new Color(255, 255, 0).getRGB(), rgbImage.getRGB(1, 1), "Bottom-right pixel should be yellow");
    }

    private WritableRaster createCMYKRaster(int width, int height) {
        // Create a DataBuffer to hold the CMYK values
        int[] data = new int[width * height * 4];
        DataBufferInt dataBuffer = new DataBufferInt(data, data.length);
        
        // Create a raster with CMYK values
        WritableRaster raster = Raster.createInterleavedRaster(dataBuffer, width, height, width * 4, 4, new int[]{0, 1, 2, 3}, null);
        
        // Set CMYK values for each pixel
        // Pixel (0, 0) - Red (C=0, M=100, Y=100, K=0)
        raster.setSample(0, 0, 0, 0); // C
        raster.setSample(0, 0, 1, 100); // M
        raster.setSample(0, 0, 2, 100); // Y
        raster.setSample(0, 0, 3, 0); // K

        // Pixel (1, 0) - Green (C=100, M=0, Y=100, K=0)
        raster.setSample(1, 0, 0, 100); // C
        raster.setSample(1, 0, 1, 0); // M
        raster.setSample(1, 0, 2, 100); // Y
        raster.setSample(1, 0, 3, 0); // K

        // Pixel (0, 1) - Blue (C=100, M=100, Y=0, K=0)
        raster.setSample(0, 1, 0, 100); // C
        raster.setSample(0, 1, 1, 100); // M
        raster.setSample(0, 1, 2, 0); // Y
        raster.setSample(0, 1, 3, 0); // K

        // Pixel (1, 1) - Yellow (C=0, M=0, Y=100, K=0)
        raster.setSample(1, 1, 0, 0); // C
        raster.setSample(1, 1, 1, 0); // M
        raster.setSample(1, 1, 2, 100); // Y
        raster.setSample(1, 1, 3, 0); // K

        return raster;
    }
}