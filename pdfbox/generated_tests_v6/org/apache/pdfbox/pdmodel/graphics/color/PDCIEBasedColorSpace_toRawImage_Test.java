package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

class PDCIEBasedColorSpace_toRawImage_Test {

    @Test
    void happyPathTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(1, 1), 1, 1, 1, 1, new int[]{0}, null);
        PDCIEBasedColorSpace instance = new PDCIEBasedColorSpaceImpl(); // Corrected this line
        BufferedImage result = instance.toRawImage(raster);
        Assertions.assertNull(result);
    }

    @Test
    void nullInputTest() throws Exception {
        PDCIEBasedColorSpace instance = new PDCIEBasedColorSpaceImpl(); // Corrected this line
        Assertions.assertThrows(NullPointerException.class, () -> instance.toRawImage(null));
    }

    @Test
    void edgeCaseTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(0, 0), 0, 0, 0, 0, new int[]{0}, null);
        PDCIEBasedColorSpace instance = new PDCIEBasedColorSpaceImpl(); // Corrected this line
        BufferedImage result = instance.toRawImage(raster);
        Assertions.assertNull(result);
    }
}