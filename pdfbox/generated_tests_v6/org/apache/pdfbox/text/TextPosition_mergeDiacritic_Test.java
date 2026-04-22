package org.apache.pdfbox.text;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextPosition_mergeDiacritic_Test {

    @Test
    public void mergeDiacritic_happyPath() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition diacritic = new TextPosition(0, 0.5f, 0.5f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "a", (int[]) null, (PDFont) null, 0.0f, 0);
        instance.mergeDiacritic(diacritic);
        Assertions.assertTrue(instance.contains(diacritic), "Diacritic should be merged into the TextPosition.");
    }

    @Test
    public void mergeDiacritic_noOverlap() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition diacritic = new TextPosition(0, 2.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "b", (int[]) null, (PDFont) null, 0.0f, 0);
        instance.mergeDiacritic(diacritic);
        Assertions.assertFalse(instance.contains(diacritic), "Diacritic should not be merged into the TextPosition.");
    }

    @Test
    public void mergeDiacritic_invalidDiacritic() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition diacritic = new TextPosition(0, 0.5f, 0.5f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "abc", (int[]) null, (PDFont) null, 0.0f, 0);
        instance.mergeDiacritic(diacritic);
        Assertions.assertFalse(instance.contains(diacritic), "Diacritic with more than one Unicode character should not be merged.");
    }
}