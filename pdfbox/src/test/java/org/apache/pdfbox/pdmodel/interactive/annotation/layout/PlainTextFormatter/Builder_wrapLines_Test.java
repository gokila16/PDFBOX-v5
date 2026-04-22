package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.*;
import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Line;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Paragraph;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.TextAttribute;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Word;

public class Builder_wrapLines_Test {

    @Test
    void wrapLinesWithTrueReturnsThis() throws Exception {
        // Setup
        Builder instance = new Builder((PDAppearanceContentStream)null);
        boolean wrapLines = true;

        // Method calls
        Builder result = instance.wrapLines(wrapLines);

        // Assertions
        assertSame(instance, result);
    }

    @Test
    void wrapLinesWithFalseReturnsThis() throws Exception {
        // Setup
        Builder instance = new Builder((PDAppearanceContentStream)null);
        boolean wrapLines = false;

        // Method calls
        Builder result = instance.wrapLines(wrapLines);

        // Assertions
        assertSame(instance, result);
    }
}