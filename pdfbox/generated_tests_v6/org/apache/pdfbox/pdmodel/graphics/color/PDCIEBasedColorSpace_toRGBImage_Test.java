package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

class PDCIEBasedColorSpace_toRGBImage_Test {

    @Test
    void happyPathTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(3 * 10 * 10), 10, 10, 10, null);
        PDCIEBasedColorSpace instance = new PDCalGray();
        BufferedImage rgbImage = instance.toRGBImage(raster);
        Assertions.assertNotNull(rgbImage);
        Assertions.assertEquals(raster.getWidth(), rgbImage.getWidth());
        Assertions.assertEquals(raster.getHeight(), rgbImage.getHeight());
    }

    @Test
    void edgeCaseTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(3 * 0 * 0), 0, 0, 0, null);
        PDCIEBasedColorSpace instance = new PDCalGray();
        BufferedImage rgbImage = instance.toRGBImage(raster);
        Assertions.assertNotNull(rgbImage);
        Assertions.assertEquals(0, rgbImage.getWidth());
        Assertions.assertEquals(0, rgbImage.getHeight());
    }

    @Test
    void nullInputTest() throws Exception {
        PDCIEBasedColorSpace instance = new PDCalGray();
        Assertions.assertThrows(NullPointerException.class, () -> instance.toRGBImage(null));
    }
}