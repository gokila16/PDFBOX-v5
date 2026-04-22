package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.awt.image.DataBufferByte;

class PDDeviceGray_toRGBImage_Test {

    private PDDeviceGray receiver = new PDDeviceGray();

    @Test
    void happyPathTest() throws IOException {
        int width = 10;
        int height = 10;
        WritableRaster raster = WritableRaster.createInterleavedRaster(new DataBufferByte(3 * width * height), width, height, width, new int[]{0, 1, 2}, null);
        BufferedImage image = receiver.toRGBImage(raster);
        org.junit.jupiter.api.Assertions.assertNotNull(image);
        org.junit.jupiter.api.Assertions.assertEquals(width, image.getWidth());
        org.junit.jupiter.api.Assertions.assertEquals(height, image.getHeight());
        org.junit.jupiter.api.Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, image.getType());
    }

    @Test
    void emptyRasterTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new DataBufferByte(0), 0, 0, 0, new int[]{0, 1, 2}, null);
        BufferedImage image = receiver.toRGBImage(raster);
        org.junit.jupiter.api.Assertions.assertNotNull(image);
        org.junit.jupiter.api.Assertions.assertEquals(0, image.getWidth());
        org.junit.jupiter.api.Assertions.assertEquals(0, image.getHeight());
    }

    @Test
    void nullRasterTest() throws Exception {
        org.junit.jupiter.api.Assertions.assertThrows(NullPointerException.class, () -> receiver.toRGBImage(null));
    }
}