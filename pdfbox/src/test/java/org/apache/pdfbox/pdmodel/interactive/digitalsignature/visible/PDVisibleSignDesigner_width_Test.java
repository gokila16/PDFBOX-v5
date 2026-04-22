package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.InputStream;
import java.lang.Float;
import java.io.ByteArrayInputStream; // Added import for ByteArrayInputStream

public class PDVisibleSignDesigner_width_Test {

    @Test
    public void widthWithPositiveValue() throws Exception {
        // Root cause: The PDVisibleSignDesigner constructor receives a null InputStream,
        // which is then passed to ImageIO.read, causing an IllegalArgumentException.
        // Fix: Provide a non-null InputStream by loading a dummy image resource.
        // This addresses the "input == null!" error.
        // The resource path assumes a dummy.png file exists in the test classpath
        // under the same package structure as this test class.
        // Corrected line: Ensure a non-null InputStream is provided.
        InputStream dummyImageStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Provide a non-null stream
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(dummyImageStream);
        float width = 100.0f;
        PDVisibleSignDesigner result = instance.width(width);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void widthWithZeroValue() throws Exception {
        InputStream dummyImageStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Provide a non-null stream
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(dummyImageStream);
        float width = 0.0f;
        PDVisibleSignDesigner result = instance.width(width);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void widthWithNegativeValue() throws Exception {
        InputStream dummyImageStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Provide a non-null stream
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(dummyImageStream);
        float width = -50.0f;
        PDVisibleSignDesigner result = instance.width(width);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void widthWithLargeValue() throws Exception {
        InputStream dummyImageStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Provide a non-null stream
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(dummyImageStream);
        float width = 1000000.5f;
        PDVisibleSignDesigner result = instance.width(width);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void widthWithNaNValue() throws Exception {
        InputStream dummyImageStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Provide a non-null stream
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(dummyImageStream);
        float width = Float.NaN;
        PDVisibleSignDesigner result = instance.width(width);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void widthWithPositiveInfinity() throws Exception {
        InputStream dummyImageStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Provide a non-null stream
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(dummyImageStream);
        float width = Float.POSITIVE_INFINITY;
        PDVisibleSignDesigner result = instance.width(width);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void widthWithNegativeInfinity() throws Exception {
        InputStream dummyImageStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Provide a non-null stream
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(dummyImageStream);
        float width = Float.NEGATIVE_INFINITY;
        PDVisibleSignDesigner result = instance.width(width);
        Assertions.assertSame(instance, result);
    }
}