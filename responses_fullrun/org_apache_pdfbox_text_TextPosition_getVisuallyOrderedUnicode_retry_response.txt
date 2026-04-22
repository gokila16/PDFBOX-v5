package org.apache.pdfbox.text;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;

public class TextPosition_getVisuallyOrderedUnicode_Test {

    @Test
    public void getVisuallyOrderedUnicode_emptyString() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "", (int[])null, (PDFont)null, 0.0f, 0);
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("", result);
    }

    @Test
    public void getVisuallyOrderedUnicode_ltrString() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "Hello World", (int[])null, (PDFont)null, 0.0f, 0);
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("Hello World", result);
    }

    @Test
    public void getVisuallyOrderedUnicode_singleRtlCharacter() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "א", (int[])null, (PDFont)null, 0.0f, 0); // Hebrew Aleph
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("א", result);
    }

    @Test
    public void getVisuallyOrderedUnicode_multiRtlStringStartingWithRtl() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "אבג", (int[])null, (PDFont)null, 0.0f, 0); // Hebrew Aleph, Bet, Gimel
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("גבא", result);
    }

    @Test
    public void getVisuallyOrderedUnicode_mixedStringRtlInMiddle() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "HelloאWorld", (int[])null, (PDFont)null, 0.0f, 0); // Hebrew Aleph in middle
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("dlroWאolleH", result);
    }

    @Test
    public void getVisuallyOrderedUnicode_mixedStringRtlAtEnd() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "Helloא", (int[])null, (PDFont)null, 0.0f, 0); // Hebrew Aleph at end
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("אolleH", result);
    }

    @Test
    public void getVisuallyOrderedUnicode_arabicRtlCharacter() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, new Matrix(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "مرحبا", (int[])null, (PDFont)null, 0.0f, 0); // Arabic for "Hello"
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("ابحرم", result); // Reversed "مرحبا"
    }
}