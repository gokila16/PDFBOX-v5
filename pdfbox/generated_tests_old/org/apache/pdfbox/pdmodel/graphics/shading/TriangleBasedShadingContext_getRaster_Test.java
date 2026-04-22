package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.image.ColorModel;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TriangleBasedShadingContext_getRaster_Test {

    // Mock class to simulate the behavior of the class containing the getRaster method
    private static class MockTriangleBasedShadingContext {
        private final int width;
        private final int height;
        private final int[] values;

        public MockTriangleBasedShadingContext(int width, int height, int[] values) {
            this.width = width;
            this.height = height;
            this.values = values;
        }

        public boolean isDataEmpty() {
            return values == null || values.length == 0;
        }

        public Object getBackground() {
            return null; // Simulating no background
        }

        public ColorModel getColorModel() {
            return BufferedImage.getColorModel(); // Using default ColorModel
        }

        public int getValueFromArray(int x, int y) {
            if (x < 0 || x >= width || y < 0 || y >= height) {
                return -1; // Out of bounds
            }
            return values[y * width + x]; // Return value from the array
        }

        public Raster getRaster(int x, int y, int w, int h) {
            WritableRaster raster = getColorModel().createCompatibleWritableRaster(w, h);
            int[] data = new int[w * h * 4];
            if (!isDataEmpty() || getBackground() != null) {
                for (int row = 0; row < h; row++) {
                    for (int col = 0; col < w; col++) {
                        int value = getValueFromArray(x + col, y + row);
                        if (value >= 0) {
                            int index = (row * w + col) * 4;
                            data[index] = value & 255;
                            value >>= 8;
                            data[index + 1] = value & 255;
                            value >>= 8;
                            data[index + 2] = value & 255;
                            data[index + 3] = 255; // Alpha channel
                        }
                    }
                }
            }
            raster.setPixels(0, 0, w, h, data);
            return raster;
        }
    }

    @Test
    void testGetRaster_withValidInput_shouldReturnCorrectRaster() {
        // Arrange
        int width = 3;
        int height = 3;
        int[] colorValues = {
            0xFF0000, 0x00FF00, 0x0000FF, // Row 1
            0xFFFF00, 0xFF00FF, 0x00FFFF, // Row 2
            0xFFFFFF, 0x000000, 0x808080  // Row 3
        };
        MockTriangleBasedShadingContext shadingContext = new MockTriangleBasedShadingContext(width, height, colorValues);

        // Act
        Raster raster = shadingContext.getRaster(0, 0, width, height);

        // Assert
        assertNotNull(raster, "Raster should not be null");
        int[] expectedPixels = {
            255, 0, 0, 255,   0, 255, 0, 255,   0, 0, 255, 255, // Row 1
            255, 255, 0, 255, 255, 0, 255, 255, 0, 255, 255, 255, // Row 2
            255, 255, 255, 255, 0, 0, 0, 255, 128, 128, 128, 255  // Row 3
        };
        int[] actualPixels = new int[width * height * 4];
        raster.getPixels(0, 0, width, height, actualPixels);
        assertArrayEquals(expectedPixels, actualPixels, "Raster pixel values do not match expected values");
    }
}