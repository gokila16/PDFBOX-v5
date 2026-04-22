package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSignDesigner_height_Test {

    @Test
    public void heightValidInput() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = 1.0f; // Changed from 0.0f to a valid positive height
        Assertions.assertNotNull(instance.height(height));
    }

    @Test
    public void heightNegativeInput() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = -1.0f;
        Assertions.assertThrows(NullPointerException.class, () -> instance.height(height));
    }

    @Test
    public void heightZeroInput() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        float height = 0.0f;
        Assertions.assertNotNull(instance.height(height));
    }
}