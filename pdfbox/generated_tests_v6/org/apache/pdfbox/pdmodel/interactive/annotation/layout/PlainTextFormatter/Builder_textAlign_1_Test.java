package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

class Builder_textAlign_1_Test {

    @Test
    void textAlignValidAlignment() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        TextAlign alignment = TextAlign.valueOf(0); // Assuming 0 is a valid alignment
        instance.textAlign(alignment);
        Assertions.assertEquals(alignment, instance.getTextAlignment());
    }

    @Test
    void textAlignInvalidAlignment() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.textAlign(TextAlign.valueOf(-1))); // Assuming -1 is invalid
    }

    @Test
    void textAlignNullAlignment() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.textAlign((TextAlign) null));
    }
}