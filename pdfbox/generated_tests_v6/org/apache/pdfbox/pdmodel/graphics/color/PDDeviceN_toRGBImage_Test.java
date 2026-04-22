package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDDeviceN_toRGBImage_Test {

    @Test
    void toRgbImageWithAttributes() throws IOException {
        PDDeviceN instance = new PDDeviceN();
        WritableRaster raster = Raster.createInterleavedRaster(new DataBuffer(DataBuffer.TYPE_INT, 1), 1, 1, 1, new int[]{0});
        BufferedImage image = instance.toRGBImage(raster);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, image.getType());
    }

    @Test
    void toRgbImageWithoutAttributes() throws IOException {
        PDDeviceN instance = new PDDeviceN();
        WritableRaster raster = Raster.createInterleavedRaster(new DataBuffer(DataBuffer.TYPE_INT, 1), 1, 1, 1, new int[]{0});
        BufferedImage image = instance.toRGBImage(raster);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, image.getType());
    }

    @Test
    void toRgbImageWithNullRaster() throws Exception {
        PDDeviceN instance = new PDDeviceN();
        Assertions.assertThrows(NullPointerException.class, () -> instance.toRGBImage(null));
    }
}