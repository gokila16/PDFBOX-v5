package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceN_getDefaultDecode_Test {

    @Test
    public void getDefaultDecodeReturnsCorrectArrayForZeroBits() throws Exception {
        PDDeviceN instance = new PDDeviceN();
        int bitsPerComponent = 0;
        float[] decode = instance.getDefaultDecode(bitsPerComponent);
        Assertions.assertArrayEquals(new float[] {0, 1}, decode);
    }

    @Test
    public void getDefaultDecodeReturnsCorrectArrayForMultipleComponents() throws Exception {
        PDDeviceN instance = new PDDeviceN();
        int bitsPerComponent = 8; // Assuming getNumberOfComponents() returns 1
        float[] decode = instance.getDefaultDecode(bitsPerComponent);
        Assertions.assertArrayEquals(new float[] {0, 1}, decode);
    }

    @Test
    public void getDefaultDecodeHandlesNegativeBitsPerComponent() throws Exception {
        PDDeviceN instance = new PDDeviceN();
        int bitsPerComponent = -1;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.getDefaultDecode(bitsPerComponent));
    }
}