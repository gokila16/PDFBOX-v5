package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextPosition_completelyContains_Test {

    @Test
    public void completelyContainsReturnsTrueWhenContained() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 5.0f, 5.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.completelyContains(tp2);
        Assertions.assertTrue(result);
    }

    @Test
    public void completelyContainsReturnsFalseWhenNotContained() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        TextPosition tp2 = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 15.0f, 15.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        boolean result = instance.completelyContains(tp2);
        Assertions.assertFalse(result);
    }

    @Test
    public void completelyContainsThrowsExceptionWhenNull() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 10.0f, 10.0f, 0.0f, 0.0f, 0.0f, "test", (int[]) null, (PDFont) null, 0.0f, 0);
        Assertions.assertThrows(NullPointerException.class, () -> instance.completelyContains((TextPosition) null));
    }
}