package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;

public class PDDeviceGray_toRGBImage_Test {

    // Assuming PDDeviceGray class is available on the classpath with a default constructor
    // and the public BufferedImage toRGBImage(WritableRaster raster) throws IOException method.
    // Hard rule 5 prevents defining the PDDeviceGray class within this test file.

    @Test
    void toRGBImage_validRaster_convertsGrayscaleToRGB() throws IOException {
        PDDeviceGray receiver = new PDDeviceGray();
        int width = 10;
        int height = 10;
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, width, height, 1, new Point(0, 0));
        int[] pixelValue = {128};
        raster.setPixel(5, 5, pixelValue);

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(width, resultImage.getWidth());
        Assertions.assertEquals(height, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
        int[] expectedRgb = {128, 128, 128};
        int[] actualRgb = resultImage.getRaster().getPixel(5, 5, (int[]) null);
        Assertions.assertArrayEquals(expectedRgb, actualRgb);
    }

    @Test
    void toRGBImage_zeroWidthRaster_returnsImageWithZeroWidth() throws IOException {
        PDDeviceGray receiver = new PDDeviceGray();
        int width = 0;
        int height = 10;
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, width, height, 1, new Point(0, 0));

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(width, resultImage.getWidth());
        Assertions.assertEquals(height, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
    }

    @Test
    void toRGBImage_zeroHeightRaster_returnsImageWithZeroHeight() throws IOException {
        PDDeviceGray receiver = new PDDeviceGray();
        int width = 10;
        int height = 0;
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, width, height, 1, new Point(0, 0));

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(width, resultImage.getWidth());
        Assertions.assertEquals(height, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
    }

    @Test
    void toRGBImage_smallRaster_1x1_convertsCorrectly() throws IOException {
        PDDeviceGray receiver = new PDDeviceGray();
        int width = 1;
        int height = 1;
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, width, height, 1, new Point(0, 0));
        int[] pixelValue = {255};
        raster.setPixel(0, 0, pixelValue);

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(width, resultImage.getWidth());
        Assertions.assertEquals(height, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
        int[] expectedRgb = {255, 255, 255};
        int[] actualRgb = resultImage.getRaster().getPixel(0, 0, (int[]) null);
        Assertions.assertArrayEquals(expectedRgb, actualRgb);
    }

    @Test
    void toRGBImage_differentGrayscaleValues_produceCorrectRGB() throws IOException {
        PDDeviceGray receiver = new PDDeviceGray();
        int width = 2;
        int height = 1;
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, width, height, 1, new Point(0, 0));
        int[] pixelValue0 = {0};
        int[] pixelValue1 = {255};
        raster.setPixel(0, 0, pixelValue0);
        raster.setPixel(1, 0, pixelValue1);

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(width, resultImage.getWidth());
        Assertions.assertEquals(height, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
        int[] expectedRgb0 = {0, 0, 0};
        int[] actualRgb0 = resultImage.getRaster().getPixel(0, 0, (int[]) null);
        Assertions.assertArrayEquals(expectedRgb0, actualRgb0);
        int[] expectedRgb1 = {255, 255, 255};
        int[] actualRgb1 = resultImage.getRaster().getPixel(1, 0, (int[]) null);
        Assertions.assertArrayEquals(expectedRgb1, actualRgb1);
    }
}