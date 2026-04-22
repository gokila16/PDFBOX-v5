package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAppearanceContentStream_setNonStrokingColor_Test {

    @Test
    void setNonStrokingColorWithValidGrayComponent() throws IOException {
        PDAppearanceStream appearance = (PDAppearanceStream) null; // Create a valid appearance stream instance
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(new float[]{0.5f}));
    }

    @Test
    void setNonStrokingColorWithValidRGBComponents() throws IOException {
        PDAppearanceStream appearance = (PDAppearanceStream) null; // Create a valid appearance stream instance
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(new float[]{0.1f, 0.2f, 0.3f}));
    }

    @Test
    void setNonStrokingColorWithInvalidComponents() throws IOException {
        PDAppearanceStream appearance = (PDAppearanceStream) null; // Create a valid appearance stream instance
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(new float[]{0.1f, 0.2f, 0.3f, 0.4f, 0.5f}));
    }
}