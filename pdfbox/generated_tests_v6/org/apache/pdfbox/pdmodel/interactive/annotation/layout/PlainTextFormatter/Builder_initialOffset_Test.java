package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Builder_initialOffset_Test {

    @Test
    void initialOffsetHappyPath() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        Builder returnedBuilder = instance.initialOffset(0.0f, 0.0f);
        Assertions.assertNotNull(returnedBuilder);
    }

    @Test
    void initialOffsetNegativeValues() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        Builder returnedBuilder = instance.initialOffset(-10.0f, -5.0f);
        Assertions.assertNotNull(returnedBuilder);
    }

    @Test
    void initialOffsetNullPointerException() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> new Builder((PDAppearanceContentStream) null).initialOffset(0.0f, 0.0f));
    }
}