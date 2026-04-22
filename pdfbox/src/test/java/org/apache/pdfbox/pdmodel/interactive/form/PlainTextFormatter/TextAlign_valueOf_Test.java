package org.apache.pdfbox.pdmodel.interactive.form.PlainTextFormatter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextAlign_valueOf_Test {

    // Assuming TextAlign is an enum defined elsewhere, e.g.:
    // public enum TextAlign {
    //     LEFT(0), CENTER(1), RIGHT(2);
    //     private final int textAlign;
    //     TextAlign(int textAlign) { this.textAlign = textAlign; }
    //     public int getTextAlign() { return textAlign; }
    //     public static TextAlign valueOf(int alignment) {
    //         for (TextAlign textAlignment : TextAlign.values()) {
    //             if (textAlignment.getTextAlign() == alignment) {
    //                 return textAlignment;
    //             }
    //         }
    //         return TextAlign.LEFT;
    //     }
    // }

    @Test
    public void valueOfReturnsLeftForZeroAlignment() throws Exception {
        // Setup:
        int alignment = 0;
        // Method calls:
        TextAlign actualTextAlign = TextAlign.valueOf(alignment);
        // Assertions:
        Assertions.assertSame(TextAlign.LEFT, actualTextAlign);
    }

    @Test
    public void valueOfReturnsCenterForOneAlignment() throws Exception {
        // Setup:
        int alignment = 1;
        // Method calls:
        TextAlign actualTextAlign = TextAlign.valueOf(alignment);
        // Assertions:
        Assertions.assertSame(TextAlign.CENTER, actualTextAlign);
    }

    @Test
    public void valueOfReturnsLeftForUnknownAlignment() throws Exception {
        // Setup:
        int alignment = 99;
        // Method calls:
        TextAlign actualTextAlign = TextAlign.valueOf(alignment);
        // Assertions:
        Assertions.assertSame(TextAlign.LEFT, actualTextAlign);
    }
}