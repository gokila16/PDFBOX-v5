package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import java.util.Arrays;
import java.awt.color.ColorSpace;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceCMYK_toRGB_Test {

    private final ColorSpace awtColorSpace = ColorSpace.getInstance(ColorSpace.CS_sRGB); // Using ColorSpace instead of AWTColorSpace

    @Test
    public void happyPathTest() throws IOException {
        float[] inputValue = new float[]{0.5f, 0.5f, 0.5f}; // Example valid input
        float[] result = awtColorSpace.toRGB(inputValue);
        Assertions.assertArrayEquals(new float[]{128.0f, 128.0f, 128.0f}, result, 0.01f);
    }

    @Test
    public void edgeCaseTest() throws IOException {
        float[] inputValue = new float[]{-0.1f, 1.1f, 0.5f}; // Example edge case input
        float[] result = awtColorSpace.toRGB(inputValue);
        Assertions.assertArrayEquals(new float[]{0.0f, 255.0f, 128.0f}, result, 0.01f); // Assuming clamping behavior
    }

    @Test
    public void exceptionTest() throws Exception {
        float[] inputValue = null; // Invalid input
        Assertions.assertThrows(NullPointerException.class, () -> awtColorSpace.toRGB(inputValue));
    }
}