package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public class PDLab_toRawImage_Test {

    @Test
    void toRawImageReturnsNull() throws Exception {
        PDLab classUnderTest = new PDLab();
        BufferedImage result = classUnderTest.toRawImage((WritableRaster) null);
        assertNull(result, "The toRawImage method should always return null.");
    }
}