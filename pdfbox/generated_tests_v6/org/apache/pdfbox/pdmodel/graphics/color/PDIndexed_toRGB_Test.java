package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.graphics.color.PDIndexed;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDIndexed_toRGB_Test {

    @Test
    public void testToRGBHappyPath() throws Exception {
        PDIndexed instance = new PDIndexed();
        instance.rgbColorTable = new int[][] { { 255, 255, 255 } }; // Initialize the rgbColorTable
        float[] value = new float[] { 0 };
        float[] result = instance.toRGB(value);
        float expectedR = 1.0f; // Replace with actual expected value
        float expectedG = 1.0f; // Replace with actual expected value
        float expectedB = 1.0f; // Replace with actual expected value
        Assertions.assertArrayEquals(new float[] { expectedR, expectedG, expectedB }, result);
    }

    @Test
    public void testToRGBIndexOutOfBounds() throws Exception {
        PDIndexed instance = new PDIndexed();
        instance.rgbColorTable = new int[][] { { 255, 255, 255 } }; // Initialize the rgbColorTable
        float[] value = new float[] { -1 };
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.toRGB(value));
    }

    @Test
    public void testToRGBInvalidLength() throws Exception {
        PDIndexed instance = new PDIndexed();
        instance.rgbColorTable = new int[][] { { 255, 255, 255 } }; // Initialize the rgbColorTable
        float[] value = new float[0];
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.toRGB(value));
    }
}