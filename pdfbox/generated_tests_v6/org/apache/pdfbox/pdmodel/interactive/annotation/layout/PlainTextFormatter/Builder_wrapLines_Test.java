package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Builder_wrapLines_Test {

    @Test
    void wrapLinesTrueSetsFlag() throws Exception {
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder instance = new org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder((PDAppearanceContentStream) null);
        instance.wrapLines(true);
        Assertions.assertTrue(instance.wrapLines, "Expected wrapLines to be true");
    }

    @Test
    void wrapLinesFalseSetsFlag() throws Exception {
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder instance = new org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder((PDAppearanceContentStream) null);
        instance.wrapLines(false);
        Assertions.assertFalse(instance.wrapLines, "Expected wrapLines to be false");
    }

    @Test
    void wrapLinesNullThrowsException() throws Exception {
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder instance = new org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder((PDAppearanceContentStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.wrapLines((Boolean) null));
    }
}