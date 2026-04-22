package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.InputStream;

public class PDVisibleSignDesigner_height_Test {

    @Test
    void height_positiveValue_setsImageHeightAndFormatterRectangleParameterAndReturnsSelf() throws Exception {
        // Setup
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = 100.5f;

        // Method calls
        PDVisibleSignDesigner result = instance.height(height);

        // Assertions
        Assertions.assertEquals(100.5f, instance.imageHeight);
        Assertions.assertEquals(100, instance.formatterRectangleParameters[3]);
        Assertions.assertSame(instance, result);
    }

    @Test
    void height_zeroValue_setsImageHeightAndFormatterRectangleParameterAndReturnsSelf() throws Exception {
        // Setup
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = 0.0f;

        // Method calls
        PDVisibleSignDesigner result = instance.height(height);

        // Assertions
        Assertions.assertEquals(0.0f, instance.imageHeight);
        Assertions.assertEquals(0, instance.formatterRectangleParameters[3]);
        Assertions.assertSame(instance, result);
    }

    @Test
    void height_negativeValue_setsImageHeightAndFormatterRectangleParameterAndReturnsSelf() throws Exception {
        // Setup
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = -50.7f;

        // Method calls
        PDVisibleSignDesigner result = instance.height(height);

        // Assertions
        Assertions.assertEquals(-50.7f, instance.imageHeight);
        Assertions.assertEquals(-50, instance.formatterRectangleParameters[3]);
        Assertions.assertSame(instance, result);
    }

    @Test
    void height_largePositiveValue_setsImageHeightAndFormatterRectangleParameterAndReturnsSelf() throws Exception {
        // Setup
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = 1000000.99f;

        // Method calls
        PDVisibleSignDesigner result = instance.height(height);

        // Assertions
        Assertions.assertEquals(1000000.99f, instance.imageHeight);
        Assertions.assertEquals(1000000, instance.formatterRectangleParameters[3]);
        Assertions.assertSame(instance, result);
    }

    @Test
    void height_smallPositiveFractionalValue_setsImageHeightAndFormatterRectangleParameterAndReturnsSelf() throws Exception {
        // Setup
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = 0.49f;

        // Method calls
        PDVisibleSignDesigner result = instance.height(height);

        // Assertions
        Assertions.assertEquals(0.49f, instance.imageHeight);
        Assertions.assertEquals(0, instance.formatterRectangleParameters[3]);
        Assertions.assertSame(instance, result);
    }
}