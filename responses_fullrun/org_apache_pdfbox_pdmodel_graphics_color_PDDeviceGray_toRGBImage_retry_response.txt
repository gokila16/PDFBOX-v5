package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

class PDDeviceGray_toRGBImage_Test {

    @Test
    void convertsSmallGrayRasterToRgbImage() throws IOException {
        // TODO: PDDeviceGray receiver construction not provided.
        PDDeviceGray receiver = PDDeviceGray.INSTANCE;
        // TODO: WritableRaster raster construction not provided. Assume a 1x1 raster with pixel value [128].
        BufferedImage tempImage = new BufferedImage(1, 1, BufferedImage.TYPE_BYTE_GRAY);
        WritableRaster raster = tempImage.getRaster();
        raster.setSample(0, 0, 0, 128);

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(1, resultImage.getWidth());
        Assertions.assertEquals(1, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
        int[] pixel = resultImage.getRaster().getPixel(0, 0, (int[]) null);
        Assertions.assertEquals(128, pixel[0]);
        Assertions.assertEquals(128, pixel[1]);
        Assertions.assertEquals(128, pixel[2]);
    }

    @Test
    void handlesZeroWidthRaster() throws IOException {
        // TODO: PDDeviceGray receiver construction not provided.
        PDDeviceGray receiver = PDDeviceGray.INSTANCE;
        // TODO: WritableRaster raster construction not provided. Assume a 0x10 raster.
        BufferedImage tempImage = new BufferedImage(0, 10, BufferedImage.TYPE_BYTE_GRAY);
        WritableRaster raster = tempImage.getRaster();

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(0, resultImage.getWidth());
        Assertions.assertEquals(10, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
    }

    @Test
    void handlesZeroHeightRaster() throws IOException {
        // TODO: PDDeviceGray receiver construction not provided.
        PDDeviceGray receiver = PDDeviceGray.INSTANCE;
        // TODO: WritableRaster raster construction not provided. Assume a 10x0 raster.
        BufferedImage tempImage = new BufferedImage(10, 0, BufferedImage.TYPE_BYTE_GRAY);
        WritableRaster raster = tempImage.getRaster();

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(10, resultImage.getWidth());
        Assertions.assertEquals(0, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
    }

    @Test
    void handlesZeroWidthAndHeightRaster() throws IOException {
        // TODO: PDDeviceGray receiver construction not provided.
        PDDeviceGray receiver = PDDeviceGray.INSTANCE;
        // TODO: WritableRaster raster construction not provided. Assume a 0x0 raster.
        BufferedImage tempImage = new BufferedImage(0, 0, BufferedImage.TYPE_BYTE_GRAY);
        WritableRaster raster = tempImage.getRaster();

        BufferedImage resultImage = receiver.toRGBImage(raster);

        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(0, resultImage.getWidth());
        Assertions.assertEquals(0, resultImage.getHeight());
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
    }
}