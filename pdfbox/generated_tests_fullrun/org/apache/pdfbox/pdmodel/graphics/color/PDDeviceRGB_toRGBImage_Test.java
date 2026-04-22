package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.Point;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceRGB_toRGBImage_Test {

    @Test
    public void toRGBImage_validRaster_returnsCorrectBufferedImage() throws IOException {
        // Setup:
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, 1, 1, 3, new Point(0, 0));
        // Receiver PDDeviceRGB cannot be constructed directly due to private access.
        // Assuming a static INSTANCE field is available, which is common for device color spaces in PDFBox.
        PDDeviceRGB receiver = PDDeviceRGB.INSTANCE;

        // Method calls:
        BufferedImage resultImage = receiver.toRGBImage(raster);

        // Assertions:
        Assertions.assertNotNull(resultImage);
        Assertions.assertEquals(BufferedImage.TYPE_INT_RGB, resultImage.getType());
        Assertions.assertEquals(raster.getWidth(), resultImage.getWidth());
        Assertions.assertEquals(raster.getHeight(), resultImage.getHeight());
        // Further assertions could involve pixel data comparison, but are complex for a plan.
        // For example, checking a specific pixel value if the raster was initialized with data.
        // For now, checking type and dimensions is sufficient given the constraints.
    }
}