package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDDeviceRGB_toRGBImage_Test {

    @Test
    public void testToRGBImage_ReturnsNonNullImage() throws IOException {
        // Arrange: Create a WritableRaster with known pixel data
        int width = 3;
        int height = 2;
        WritableRaster raster = WritableRaster.createInterleavedRaster(
            new java.awt.image.DataBufferInt(new int[width * height * 3], width * height * 3),
            width, height, width * 3, 3, new int[]{0, 1, 2}, null
        );

        // Act: Create an instance of PDDeviceRGB directly
        PDDeviceRGB deviceRGB = new PDDeviceRGB(); // Assuming PDDeviceRGB has a public constructor

        // Call the method under test
        BufferedImage resultImage = deviceRGB.toRGBImage(raster);

        // Assert: Verify that the resulting image is not null
        assertNotNull(resultImage, "The resulting image should not be null");
    }
}