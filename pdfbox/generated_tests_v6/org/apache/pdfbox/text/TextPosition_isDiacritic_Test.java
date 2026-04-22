package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TextPosition_isDiacritic_Test {

    @Test
    void testIsDiacriticWithValidDiacriticCharacter() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "́", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.isDiacritic();
        Assertions.assertTrue(result);
    }

    @Test
    void testIsDiacriticWithNonDiacriticCharacter() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "a", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.isDiacritic();
        Assertions.assertFalse(result);
    }

    @Test
    void testIsDiacriticWithProlongedSoundMark() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "ー", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.isDiacritic();
        Assertions.assertFalse(result);
    }

    @Test
    void testIsDiacriticWithInvalidLength() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "abc", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.isDiacritic();
        Assertions.assertFalse(result);
    }
}