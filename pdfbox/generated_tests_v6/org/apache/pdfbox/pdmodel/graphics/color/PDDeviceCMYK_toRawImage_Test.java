package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceCMYK_toRawImage_Test {

    public BufferedImage toRawImage(WritableRaster raster) throws IOException {
        // Device CMYK is not specified, as its the colors of whatever device you use.
        // The user should fallback to the RGB image
        return null;
    }

    @Test
    public void happyPathTest() throws Exception {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new int[10], 1, 1, 1, null);
        BufferedImage image = toRawImage(raster);
        Assertions.assertNotNull(image);
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> toRawImage(null));
    }

    @Test
    public void edgeCaseTest() throws Exception {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new int[10], 1, 1, 1, null);
        BufferedImage image = toRawImage(raster);
        Assertions.assertNotNull(image);
    }
}