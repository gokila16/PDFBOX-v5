package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextPosition_getVisuallyOrderedUnicode_Test {

    @Test
    public void testGetVisuallyOrderedUnicodeWithLTRText() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "Hello World", (int[]) null, (PDFont) null, 0.0f, 0);
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("Hello World", result);
    }

    @Test
    public void testGetVisuallyOrderedUnicodeWithRTLText() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "שלום עולם", (int[]) null, (PDFont) null, 0.0f, 0);
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("םולע םולש", result);
    }

    @Test
    public void testGetVisuallyOrderedUnicodeWithMixedText() throws Exception {
        Matrix matrix = new Matrix(); // Create a valid Matrix instance
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "Hello שלום", (int[]) null, (PDFont) null, 0.0f, 0);
        String result = instance.getVisuallyOrderedUnicode();
        Assertions.assertEquals("םולש Hello", result);
    }
}