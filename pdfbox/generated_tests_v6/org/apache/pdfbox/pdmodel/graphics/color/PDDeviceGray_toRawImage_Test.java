package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSName;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDDeviceGray_toRawImage_Test {

    private final PDDeviceGray receiver = PDDeviceGray.INSTANCE;

    @Test
    void happyPathToRawImage() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(1, 1), 1, 1, 1, 1, new int[]{0}, null);
        BufferedImage image = receiver.toRawImage(raster);
        Assertions.assertNotNull(image);
    }

    @Test
    void edgeCaseToRawImage() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(0, 0), 0, 0, 0, 0, new int[]{0}, null);
        BufferedImage image = receiver.toRawImage(raster);
        Assertions.assertNotNull(image);
    }

    @Test
    void nullInputToRawImage() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> receiver.toRawImage(null));
    }
}