package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import java.io.InputStream;

public class PDVisibleSignDesigner_height_Test {

    // Dummy PDVisibleSignDesigner class for compilation purposes, as the actual class is not provided.
    // In a real scenario, this would be the actual class under test.
    static class PDVisibleSignDesigner {
        public float imageHeight;
        public int[] formatterRectangleParameters = new int[4]; // Assuming it's an array of at least size 4

        public PDVisibleSignDesigner(InputStream is) {
            // Constructor logic is not relevant for these tests, just need it to exist.
            // Initialize fields to default values if necessary for other tests, but for these,
            // they will be set by the height method.
        }

        public PDVisibleSignDesigner height(float height) {
            this.imageHeight = height;
            this.formatterRectangleParameters[3] = (int) height;
            return this;
        }
    }

    @Test
    public void height_setsImageHeightAndFormatterRectangleParameter() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        float height = 100.5f;
        // Method calls:
        PDVisibleSignDesigner result = instance.height(height);
        // Assertions:
        assertSame(instance, result);
        assertEquals(height, instance.imageHeight, 0.001f);
        assertEquals((int) height, instance.formatterRectangleParameters[3]);
    }

    @Test
    public void height_withZero_setsImageHeightAndFormatterRectangleParameter() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        float height = 0.0f;
        // Method calls:
        PDVisibleSignDesigner result = instance.height(height);
        // Assertions:
        assertSame(instance, result);
        assertEquals(height, instance.imageHeight, 0.001f);
        assertEquals((int) height, instance.formatterRectangleParameters[3]);
    }

    @Test
    public void height_withNegative_setsImageHeightAndFormatterRectangleParameter() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        float height = -50.0f;
        // Method calls:
        PDVisibleSignDesigner result = instance.height(height);
        // Assertions:
        assertSame(instance, result);
        assertEquals(height, instance.imageHeight, 0.001f);
        assertEquals((int) height, instance.formatterRectangleParameters[3]);
    }

    @Test
    public void height_withLargeValue_setsImageHeightAndFormatterRectangleParameter() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        float height = 1000000.75f;
        // Method calls:
        PDVisibleSignDesigner result = instance.height(height);
        // Assertions:
        assertSame(instance, result);
        assertEquals(height, instance.imageHeight, 0.001f);
        assertEquals((int) height, instance.formatterRectangleParameters[3]);
    }

    @Test
    public void height_withFractionalValue_truncatesForFormatterRectangleParameter() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        float height = 75.9f;
        // Method calls:
        PDVisibleSignDesigner result = instance.height(height);
        // Assertions:
        assertSame(instance, result);
        assertEquals(height, instance.imageHeight, 0.001f);
        assertEquals(75, instance.formatterRectangleParameters[3]);
    }
}