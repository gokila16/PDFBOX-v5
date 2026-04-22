package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDDeviceCMYK_toRawImage_Test {

    @Test
    public void toRawImageReturnsNull() throws IOException {
        // Setup
        PDDeviceCMYK pdDeviceCMYK = new PDDeviceCMYK();
        WritableRaster raster = (WritableRaster) null;

        // Method calls
        BufferedImage result = pdDeviceCMYK.toRawImage(raster);

        // Assertions
        assertNull(result);
    }
}