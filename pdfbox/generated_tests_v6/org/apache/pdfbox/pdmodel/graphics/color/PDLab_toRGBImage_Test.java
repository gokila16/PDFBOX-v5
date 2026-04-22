package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.common.PDRange;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDLab_toRGBImage_Test {

    public BufferedImage toRGBImage(WritableRaster raster) throws IOException {
        int width = raster.getWidth();
        int height = raster.getHeight();

        BufferedImage rgbImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        WritableRaster rgbRaster = rgbImage.getRaster();

        PDRange aRange = PDRange.getARange(); // Corrected method call
        PDRange bRange = PDRange.getBRange(); // Corrected method call
        float minA = aRange.getMin();
        float maxA = aRange.getMax();
        float minB = bRange.getMin();
        float maxB = bRange.getMax();
        float deltaA = maxA - minA;
        float deltaB = maxB - minB;

        // always three components: ABC
        float[] abc = new float[3];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                raster.getPixel(x, y, abc);

                // 0..255 -> 0..1
                abc[0] /= 255;
                abc[1] /= 255;
                abc[2] /= 255;

                // scale to range
                abc[0] *= 100;
                abc[1] = minA + abc[1] * deltaA;
                abc[2] = minB + abc[2] * deltaB;

                float[] rgb = PDLab_toRGBImage.toRGB(abc); // Corrected method call

                // 0..1 -> 0..255
                rgb[0] *= 255;
                rgb[1] *= 255;
                rgb[2] *= 255;

                rgbRaster.setPixel(x, y, rgb);
            }
        }

        return rgbImage;
    }

    @Test
    public void happyPathTest() throws IOException {
        int width = 10;
        int height = 10;
        WritableRaster raster = WritableRaster.createInterleavedRaster(new DataBufferByte(3 * width * height, true), width, height, width, new int[]{0, 1, 2}, null);
        // Fill raster with test data
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                raster.setPixel(x, y, new int[]{255, 0, 0}); // Red color
            }
        }
        BufferedImage rgbImage = toRGBImage(raster);
        Assertions.assertNotNull(rgbImage);
        Assertions.assertEquals(width, rgbImage.getWidth());
        Assertions.assertEquals(height, rgbImage.getHeight());
    }

    @Test
    public void edgeCaseTest() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(new DataBufferByte(3 * 0 * 0, true), 0, 0, 0, new int[]{0, 1, 2}, null);
        BufferedImage rgbImage = toRGBImage(raster);
        Assertions.assertNotNull(rgbImage);
        Assertions.assertEquals(0, rgbImage.getWidth());
        Assertions.assertEquals(0, rgbImage.getHeight());
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> toRGBImage(null));
    }
}