package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.image.DataBufferInt;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDIndexed_toRGBImage_Test {

    private static final int actualMaxIndex = 3; // Assuming a maximum index for the lookup table
    private static final int[] rgbColorTable = new int[] {0xFF0000, 0x00FF00, 0x0000FF, 0xFFFFFF}; // Example RGB values

    @Test
    public void toRGBImage_happyPath() throws IOException {
        WritableRaster raster = Raster.createInterleavedRaster(new DataBufferInt(new int[]{0, 1, 2, 3}, 4), 2, 2, 2, new int[]{0});
        PDIndexed instance = new PDIndexed();
        BufferedImage rgbImage = instance.toRGBImage(raster);
        
        Assertions.assertNotNull(rgbImage);
        Assertions.assertEquals(2, rgbImage.getWidth());
        Assertions.assertEquals(2, rgbImage.getHeight());
        Assertions.assertEquals(rgbColorTable[0], rgbImage.getRGB(0, 0));
        Assertions.assertEquals(rgbColorTable[1], rgbImage.getRGB(1, 0));
        Assertions.assertEquals(rgbColorTable[2], rgbImage.getRGB(0, 1));
        Assertions.assertEquals(rgbColorTable[3], rgbImage.getRGB(1, 1));
    }

    @Test
    public void toRGBImage_edgeCase_emptyRaster() throws IOException {
        WritableRaster raster = Raster.createInterleavedRaster(new DataBufferInt(new int[]{}, 0), 0, 0, 0, new int[]{});
        PDIndexed instance = new PDIndexed();
        BufferedImage rgbImage = instance.toRGBImage(raster);
        
        Assertions.assertNotNull(rgbImage);
        Assertions.assertEquals(0, rgbImage.getWidth());
        Assertions.assertEquals(0, rgbImage.getHeight());
    }

    @Test
    public void toRGBImage_exceptionHandling_nullRaster() throws Exception {
        PDIndexed instance = new PDIndexed();
        Assertions.assertThrows(NullPointerException.class, () -> instance.toRGBImage(null));
    }
}