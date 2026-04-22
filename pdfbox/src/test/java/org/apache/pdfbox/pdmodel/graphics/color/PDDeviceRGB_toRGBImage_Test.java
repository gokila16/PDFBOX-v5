package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.Point;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDDeviceRGB_toRGBImage_Test {

    @Test
    void toRGBImage_validRaster_returnsCorrectBufferedImage() throws IOException {
        // Setup
        PDDeviceRGB receiver = new PDDeviceRGB();
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, 100, 50, 3, new Point(0, 0));

        // Method calls
        BufferedImage image = receiver.toRGBImage(raster);

        // Assertions
        assertNotNull(image);
        assertEquals(100, image.getWidth());
        assertEquals(50, image.getHeight());
        assertEquals(BufferedImage.TYPE_INT_RGB, image.getType());
        assertEquals(raster.getWidth(), image.getRaster().getWidth());
        assertEquals(raster.getHeight(), image.getRaster().getHeight());
    }

    @Test
    void toRGBImage_nullRaster_throwsNullPointerException() {
        // Setup
        PDDeviceRGB receiver = new PDDeviceRGB();
        WritableRaster raster = null;

        // Method calls & Assertions
        assertThrows(NullPointerException.class, () -> receiver.toRGBImage(raster));
    }
}