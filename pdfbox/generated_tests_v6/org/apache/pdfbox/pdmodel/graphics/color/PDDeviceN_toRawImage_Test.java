package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDDeviceN {
    public BufferedImage toRawImage(WritableRaster raster) {
        // We don't know how to convert that.
        return null;
    }
}

public class PDDeviceN_toRawImage_Test {

    @Test
    public void happyPathToRawImage() throws Exception {
        WritableRaster raster = WritableRaster.createInterleavedRaster(java.awt.image.DataBuffer.TYPE_BYTE, 100, 100, 4, null);
        BufferedImage result = new PDDeviceN().toRawImage(raster);
        Assertions.assertNotNull(result);
    }

    @Test
    public void nullInputToRawImage() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> new PDDeviceN().toRawImage((WritableRaster) null));
    }

    @Test
    public void edgeCaseToRawImage() throws Exception {
        WritableRaster raster = WritableRaster.createInterleavedRaster(java.awt.image.DataBuffer.TYPE_BYTE, 1, 1, 4, null);
        BufferedImage result = new PDDeviceN().toRawImage(raster);
        Assertions.assertNull(result);
    }
}