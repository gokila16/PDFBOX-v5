package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.awt.image.DataBufferInt;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNull;

public class PDDeviceCMYK_toRawImage_Test {

    @Test
    public void testToRawImageReturnsNullForNullRaster() throws IOException {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        WritableRaster nullRaster = null;

        // Act
        BufferedImage resultImage = deviceCMYK.toRawImage(nullRaster);

        // Assert
        assertNull(resultImage, "Expected toRawImage to return null for null WritableRaster");
    }

    @Test
    public void testToRawImageReturnsNullForEmptyRaster() throws IOException {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        WritableRaster emptyRaster = WritableRaster.createInterleavedRaster(new DataBufferInt(new int[0], 0), 0, 0, 0, null);

        // Act
        BufferedImage resultImage = deviceCMYK.toRawImage(emptyRaster);

        // Assert
        assertNull(resultImage, "Expected toRawImage to return null for an empty WritableRaster");
    }

    @Test
    public void testToRawImageReturnsNullForValidRaster() throws IOException {
        // Arrange
        PDDeviceCMYK deviceCMYK = new PDDeviceCMYK();
        // Create a valid raster with a proper data array
        int[] data = new int[100 * 100 * 4]; // 100x100 pixels with 4 bands (CMYK)
        WritableRaster validRaster = WritableRaster.createInterleavedRaster(new DataBufferInt(data, data.length), 100, 100, 100, null);

        // Act
        BufferedImage resultImage = deviceCMYK.toRawImage(validRaster);

        // Assert
        assertNull(resultImage, "Expected toRawImage to return null for a valid WritableRaster");
    }
}