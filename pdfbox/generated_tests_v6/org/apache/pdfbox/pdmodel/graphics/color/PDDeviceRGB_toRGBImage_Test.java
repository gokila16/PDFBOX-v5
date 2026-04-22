package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.awt.image.DataBuffer; // Added import for DataBuffer
import java.awt.Point; // Added import for Point
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceRGB_toRGBImage_Test {

    @Test
    public void happyPathTest() throws IOException {
        WritableRaster raster = WritableRaster.createBandedRaster(DataBuffer.TYPE_BYTE, 1, 1, 3, new Point(0, 0));
        BufferedImage image = PDDeviceRGB.INSTANCE.toRGBImage(raster);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(1, image.getWidth());
        Assertions.assertEquals(1, image.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, image.getType());
    }

    @Test
    public void edgeCaseTest() throws IOException {
        WritableRaster raster = WritableRaster.createBandedRaster(DataBuffer.TYPE_BYTE, 0, 0, 3, new Point(0, 0));
        BufferedImage image = PDDeviceRGB.INSTANCE.toRGBImage(raster);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(0, image.getWidth());
        Assertions.assertEquals(0, image.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, image.getType());
    }

    @Test
    public void nullRasterTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> PDDeviceRGB.INSTANCE.toRGBImage(null));
    }
}