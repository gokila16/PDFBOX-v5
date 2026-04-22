package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDCIEBasedColorSpace_toRawImage_Test {

    @Test
    void returnsNullForAnyRaster() throws IOException {
        // Setup
        PDCIEBasedColorSpace instance = new PDCalGray();
        WritableRaster raster = (WritableRaster) null;

        // Method calls
        BufferedImage result = instance.toRawImage(raster);

        // Assertions
        assertNull(result);
    }
}