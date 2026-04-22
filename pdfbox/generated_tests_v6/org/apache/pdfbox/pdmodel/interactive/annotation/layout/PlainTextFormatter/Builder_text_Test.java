package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Builder_text_Test {

    @Test
    void happyPathTextContentTest() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        PlainText textContent = new PlainText("test");
        Builder result = instance.text(textContent);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(textContent, result.textContent);
    }

    @Test
    void nullTextContentTest() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.text((PlainText) null));
    }

    @Test
    void emptyTextContentTest() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        PlainText textContent = new PlainText("");
        Builder result = instance.text(textContent);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(textContent, result.textContent);
    }
}