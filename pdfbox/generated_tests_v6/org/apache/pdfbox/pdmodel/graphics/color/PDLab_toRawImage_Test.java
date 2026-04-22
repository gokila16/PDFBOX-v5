package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

public class PDLab_toRawImage_Test {

    public BufferedImage toRawImage(WritableRaster raster) {
        // Not handled at the moment.
        return null;
    }

    @Test
    void happyPathToRawImage() throws Exception {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(1, 1), 1, 1, 1, 1, new int[]{0}, null);
        BufferedImage result = toRawImage(raster);
        Assertions.assertNotNull(result);
    }

    @Test
    void nullInputToRawImage() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> toRawImage((WritableRaster) null));
    }

    @Test
    void edgeCaseToRawImage() throws Exception {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new java.awt.image.DataBufferByte(1, 1), 1, 1, 1, 1, new int[]{0}, null);
        BufferedImage result = toRawImage(raster);
        Assertions.assertNull(result);
    }
}