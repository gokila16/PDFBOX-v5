package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDCIEBasedColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;

public class PDCIEBasedColorSpace_toRawImage_Test {

    @Test
    void toRawImageReturnsNull() throws IOException {
        // Setup:
        PDCIEBasedColorSpace instance = new PDCalGray();
        WritableRaster raster = WritableRaster.createBandedRaster(DataBuffer.TYPE_BYTE, 1, 1, 1, new Point(0, 0));

        // Method calls:
        BufferedImage resultBufferedImage = instance.toRawImage(raster);

        // Assertions:
        assertNull(resultBufferedImage);
    }
}