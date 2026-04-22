package org.apache.pdfbox.rendering.SoftMask;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SoftPaintContext_getRaster_Test {

    private SoftPaintContext context;
    private BufferedImage maskImage;
    private ColorModel colorModel;

    @BeforeEach
    void setUp() {
        // Initialize the SoftPaintContext and the mask image for testing
        colorModel = ColorModel.getRGBdefault();
        context = new SoftPaintContext(colorModel);
        
        // Create a simple mask image with a gradient for testing
        maskImage = new BufferedImage(10, 10, BufferedImage.TYPE_BYTE_GRAY);
        WritableRaster maskRaster = maskImage.getRaster();
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                int grayValue = (x + y) * 255 / 18; // Simple gradient
                maskRaster.setSample(x, y, 0, grayValue);
            }
        }
        context.setMask(maskImage);
    }

    @Test
    void testGetRaster_withValidParameters() {
        // Given parameters for the getRaster method
        int x1 = 0;
        int y1 = 0;
        int width = 10;
        int height = 10;

        // When calling the getRaster method
        Raster outputRaster = context.getRaster(x1, y1, width, height);

        // Then the output raster should not be null
        assertNotNull(outputRaster);

        // And the output raster should have the expected dimensions
        assertArrayEquals(new int[]{width, height}, new int[]{outputRaster.getWidth(), outputRaster.getHeight()});

        // Additionally, we can check some pixel values
        int[] pixel = new int[4];
        outputRaster.getPixel(0, 0, pixel);
        // Check the alpha value based on the mask (should be affected by the gradient)
        int expectedAlpha = (0 * 255) / 255; // For the top-left corner
        assertArrayEquals(new int[]{0, 0, 0, expectedAlpha}, pixel);
    }

    @Test
    void testGetRaster_withNegativeCoordinates() {
        // Given parameters that are out of bounds
        int x1 = -5;
        int y1 = -5;
        int width = 10;
        int height = 10;

        // When calling the getRaster method
        Raster outputRaster = context.getRaster(x1, y1, width, height);

        // Then the output raster should not be null
        assertNotNull(outputRaster);

        // And the output raster should have the expected dimensions
        assertArrayEquals(new int[]{width, height}, new int[]{outputRaster.getWidth(), outputRaster.getHeight()});

        // Check the pixel values for the out-of-bounds area
        int[] pixel = new int[4];
        outputRaster.getPixel(0, 0, pixel);
        // Check the alpha value (should be affected by the background color)
        int expectedAlpha = (0 * 255) / 255; // Assuming background color is black
        assertArrayEquals(new int[]{0, 0, 0, expectedAlpha}, pixel);
    }
}