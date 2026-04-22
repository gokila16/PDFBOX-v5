package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;

public class PDDeviceGray_toRawImage_Test {

    @Test
    public void toRawImageReturnsNull() throws IOException {
        // Setup:
        // receiver could not be resolved — do not guess construction code.
        // Using the simplest possible construction for PDDeviceGray.
        PDDeviceGray receiver = new PDDeviceGray();
        // WritableRaster construction not provided.
        // Using null as the simplest possible value for the parameter.
        WritableRaster raster = null;

        // Method calls:
        BufferedImage actualBufferedImage = receiver.toRawImage(raster);

        // Assertions:
        Assertions.assertEquals(null, actualBufferedImage);
    }
}