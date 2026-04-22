package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSignDesigner_width_Test {

    @Test
    public void happyPathWidthTest() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float width = 0.0f;
        Assertions.assertNotNull(instance.width(width));
    }

    @Test
    public void edgeCaseNegativeWidthTest() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float width = -1.0f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.width(width));
    }

    @Test
    public void edgeCaseZeroWidthTest() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float width = 0.0f;
        Assertions.assertNotNull(instance.width(width));
    }
}