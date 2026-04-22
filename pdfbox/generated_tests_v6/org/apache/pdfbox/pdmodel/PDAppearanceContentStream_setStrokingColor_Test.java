package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAppearanceContentStream_setStrokingColor_Test {

    @Test
    void testSetStrokingColorWithGray() throws IOException {
        PDAppearanceStream appearance = new PDAppearanceStream();
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[]{0.5f};
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(components));
    }

    @Test
    void testSetStrokingColorWithRGB() throws IOException {
        PDAppearanceStream appearance = new PDAppearanceStream();
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[]{0.1f, 0.2f, 0.3f};
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(components));
    }

    @Test
    void testSetStrokingColorWithInvalidComponents() throws IOException {
        PDAppearanceStream appearance = new PDAppearanceStream();
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[0];
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(components));
    }
}