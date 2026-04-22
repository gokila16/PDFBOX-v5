package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDDeviceGray_toRawImage_Test {

    @Test
    public void testToRawImage_WithValidWritableRaster_ReturnsBufferedImage() throws IOException {
        // Arrange: Create a WritableRaster with a specific size
        int width = 10;
        int height = 10;
        // Create a DataBuffer with the correct size (1 byte per pixel for grayscale)
        DataBufferByte dataBuffer = new DataBufferByte(width * height);
        WritableRaster writableRaster = Raster.createInterleavedRaster(dataBuffer, width, height, width, null);

        // Act: Call the toRawImage method
        PDDeviceGray deviceGray = PDDeviceGray.INSTANCE; // Assuming there's a singleton instance
        BufferedImage resultImage = deviceGray.toRawImage(writableRaster);

        // Assert: Verify that the result is not null
        assertNotNull(resultImage, "The result image should not be null when a valid WritableRaster is provided.");
    }
}