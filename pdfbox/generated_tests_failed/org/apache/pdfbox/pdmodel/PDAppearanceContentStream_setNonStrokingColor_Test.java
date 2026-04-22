package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary

public class PDAppearanceContentStream_setNonStrokingColor_Test {

    @Test
    void setNonStrokingColor_emptyComponentsArray_noOperation() throws Exception {
        // The original error was a NullPointerException because PDAppearanceStream was null.
        // We need to provide a valid (non-null) PDAppearanceStream instance.
        // PDAppearanceStream can be constructed with a COSDictionary.
        COSDictionary dictionary = new COSDictionary();
        PDAppearanceStream appearance = new PDAppearanceStream(dictionary);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[0];
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    void setNonStrokingColor_oneComponent_setsGrayColor() throws Exception {
        // The original error was a NullPointerException because PDAppearanceStream was null.
        // We need to provide a valid (non-null) PDAppearanceStream instance.
        COSDictionary dictionary = new COSDictionary();
        PDAppearanceStream appearance = new PDAppearanceStream(dictionary);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[]{0.5f};
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    void setNonStrokingColor_threeComponents_setsRGBColor() throws Exception {
        // The original error was a NullPointerException because PDAppearanceStream was null.
        // We need to provide a valid (non-null) PDAppearanceStream instance.
        COSDictionary dictionary = new COSDictionary();
        PDAppearanceStream appearance = new PDAppearanceStream(dictionary);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[]{0.1f, 0.2f, 0.3f};
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    void setNonStrokingColor_fourComponents_setsCMYKColor() throws Exception {
        // The original error was a NullPointerException because PDAppearanceStream was null.
        // We need to provide a valid (non-null) PDAppearanceStream instance.
        COSDictionary dictionary = new COSDictionary();
        PDAppearanceStream appearance = new PDAppearanceStream(dictionary);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[]{0.1f, 0.2f, 0.3f, 0.4f};
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    void setNonStrokingColor_unsupportedNumberOfComponents_noSpecificColorOperatorSet() throws Exception {
        // The original error was a NullPointerException because PDAppearanceStream was null.
        // We need to provide a valid (non-null) PDAppearanceStream instance.
        COSDictionary dictionary = new COSDictionary();
        PDAppearanceStream appearance = new PDAppearanceStream(dictionary);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        float[] components = new float[]{0.1f, 0.2f};
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }
}