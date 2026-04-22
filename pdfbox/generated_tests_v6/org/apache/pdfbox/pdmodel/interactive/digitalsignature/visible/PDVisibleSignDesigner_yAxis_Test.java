package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner;

class PDVisibleSignDesigner_yAxis_Test {

    @Test
    void testYAxisHappyPath() throws IOException {
        InputStream inputStream = (InputStream) null;
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(inputStream);
        instance.yAxis(0.0f);
        Assertions.assertNotNull(instance);
    }

    @Test
    void testYAxisEdgeCase() throws IOException {
        InputStream inputStream = (InputStream) null;
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(inputStream);
        instance.yAxis(-1.0f);
        Assertions.assertNotNull(instance);
    }

    @Test
    void testYAxisNullInput() throws IOException {
        InputStream inputStream = (InputStream) null;
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(inputStream);
        Assertions.assertThrows(NullPointerException.class, () -> instance.yAxis((Float) null));
    }
}