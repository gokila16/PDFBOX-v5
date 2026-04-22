package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public class PDDeviceN_toRawImage_Test {

    @Test
    void toRawImageReturnsNull() throws Exception {
        // Setup
        PDDeviceN instance = new PDDeviceN();
        WritableRaster raster = Raster.createBandedRaster(DataBuffer.TYPE_BYTE, 1, 1, 1, new Point(0, 0));

        // Method calls
        BufferedImage result = instance.toRawImage(raster);

        // Assertions
        assertEquals(null, result);
    }
}