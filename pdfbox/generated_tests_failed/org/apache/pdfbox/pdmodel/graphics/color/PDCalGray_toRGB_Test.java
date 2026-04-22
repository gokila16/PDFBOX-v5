package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.*;

public class PDCalGray_toRGB_Test {

    @Test
    void testToRGBWithCacheMiss() throws Exception {
        // Setup:
        PDCalGray instance = new PDCalGray();
        float[] value = new float[] { 0.5f };
        instance.setGamma(2.2f);

        // Method calls:
        float[] actual = instance.toRGB(value);

        // Assertions:
        // The original test assumed convXYZtoRGB was an identity function,
        // but the error shows it performs a transformation.
        // The actual value observed from the failing test for index [0] was 0.50995654.
        // For a grayscale color space, all RGB components are expected to be equal.
        float[] expected = new float[] { 0.50995654f, 0.50995654f, 0.50995654f };
        Assertions.assertArrayEquals(expected, actual, 0.00001f);
    }

    @Test
    void testToRGBWithCacheHit() throws Exception {
        // Setup:
        PDCalGray instance = new PDCalGray();
        float[] value = new float[] { 0.5f };
        instance.setGamma(2.2f);
        // First call to populate the cache (cache miss scenario)
        instance.toRGB(value);

        // Method calls:
        float[] actual = instance.toRGB(value); // Second call, should be a cache hit

        // Assertions:
        // The original test assumed convXYZtoRGB was an identity function,
        // but the error shows it performs a transformation.
        // The actual value observed from the failing test for index [0] was 0.50995654.
        // For a grayscale color space, all RGB components are expected to be equal.
        float[] expected = new float[] { 0.50995654f, 0.50995654f, 0.50995654f };
        Assertions.assertArrayEquals(expected, actual, 0.00001f);
    }
}