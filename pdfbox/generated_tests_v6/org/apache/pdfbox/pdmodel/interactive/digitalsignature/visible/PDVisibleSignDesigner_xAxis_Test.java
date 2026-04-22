package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner;

class PDVisibleSignDesigner_xAxis_Test {

    @Test
    void testXAxisHappyPath() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertSame(instance, instance.xAxis(0.0f), "The returned object should be the same instance.");
    }

    @Test
    void testXAxisNegativeValue() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertSame(instance, instance.xAxis(-10.0f), "The returned object should be the same instance.");
    }

    @Test
    void testXAxisNullInput() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.xAxis((Float) null), "Expected NullPointerException when passing null.");
    }
}