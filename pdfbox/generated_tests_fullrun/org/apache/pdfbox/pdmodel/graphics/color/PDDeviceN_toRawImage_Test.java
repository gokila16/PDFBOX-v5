package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDDeviceN_toRawImage_Test
{
    @Test
    public void returnsNullForAnyWritableRaster() throws Exception
    {
        // Setup
        PDDeviceN instance = new PDDeviceN();
        // Construct a WritableRaster instance
        BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_BYTE_GRAY);
        WritableRaster raster = dummyImage.getRaster();

        // Method calls
        BufferedImage returnedImage = instance.toRawImage(raster);

        // Assertions
        Assertions.assertNull(returnedImage);
    }
}