package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.color.ColorSpace;

class PDJPXColorSpace_getDefaultDecode_Test {

    @Test
    void happyPathGetDefaultDecode() throws Exception {
        PDJPXColorSpace instance = new PDJPXColorSpace((ColorSpace) null);
        int bitsPerComponent = 0;
        float[] expectedDecodeArray = {/* expected values based on the ColorSpace */};
        float[] resultArray = instance.getDefaultDecode(bitsPerComponent);
        assertArrayEquals(expectedDecodeArray, resultArray);
    }

    @Test
    void edgeCaseGetDefaultDecode() throws Exception {
        PDJPXColorSpace instance = new PDJPXColorSpace((ColorSpace) null);
        int bitsPerComponent = -1;
        assertThrows(IllegalArgumentException.class, () -> instance.getDefaultDecode(bitsPerComponent));
    }

    @Test
    void nullColorSpaceGetDefaultDecode() throws Exception {
        PDJPXColorSpace instance = new PDJPXColorSpace((ColorSpace) null);
        int bitsPerComponent = 0;
        assertThrows(IllegalArgumentException.class, () -> instance.getDefaultDecode(bitsPerComponent));
    }
}