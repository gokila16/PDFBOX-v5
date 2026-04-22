package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceCMYK_toRGBImage_Test {

    @Test
    public void happyPathTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(null, 10, 10, 10, 3, (java.awt.Point) null);
        BufferedImage image = toRGBImage(raster);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(10, image.getWidth());
        Assertions.assertEquals(10, image.getHeight());
    }

    @Test
    public void nullRasterTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> toRGBImage(null));
    }

    @Test
    public void edgeCaseRasterTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(null, 0, 0, 0, 3, (java.awt.Point) null);
        BufferedImage image = toRGBImage(raster);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(0, image.getWidth());
        Assertions.assertEquals(0, image.getHeight());
    }

    public BufferedImage toRGBImage(WritableRaster raster) throws IOException {
        // Implementation of the method is assumed to be present
        return null; // Placeholder return to satisfy compilation
    }
}