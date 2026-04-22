package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;

public class PDAppearanceContentStream_setStrokingColor_Test {

    @Test
    void setStrokingColor_emptyComponentsArray_throwsIOException() throws IOException {
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream)null);
        float[] components = new float[0];
        Assertions.assertThrows(IOException.class, () -> instance.setStrokingColor(components));
    }

    @Test
    void setStrokingColor_oneComponent_throwsIOException() throws IOException {
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream)null);
        float[] components = {0.5f};
        Assertions.assertThrows(IOException.class, () -> instance.setStrokingColor(components));
    }

    @Test
    void setStrokingColor_threeComponents_throwsIOException() throws IOException {
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream)null);
        float[] components = {1.0f, 0.0f, 0.0f};
        Assertions.assertThrows(IOException.class, () -> instance.setStrokingColor(components));
    }

    @Test
    void setStrokingColor_fourComponents_throwsIOException() throws IOException {
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream)null);
        float[] components = {0.0f, 1.0f, 0.0f, 0.0f};
        Assertions.assertThrows(IOException.class, () -> instance.setStrokingColor(components));
    }

    @Test
    void setStrokingColor_twoComponents_throwsIOException() throws IOException {
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream)null);
        float[] components = {0.5f, 0.5f};
        Assertions.assertThrows(IOException.class, () -> instance.setStrokingColor(components));
    }
}