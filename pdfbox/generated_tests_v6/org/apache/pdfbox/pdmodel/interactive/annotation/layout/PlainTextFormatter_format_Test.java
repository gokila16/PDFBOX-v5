package org.apache.pdfbox.pdmodel.interactive.annotation.layout;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Line;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Paragraph;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.TextAttribute;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Word;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PlainTextFormatter_format_Test {

    private PlainTextFormatter formatter;
    private TextContent textContent;
    private boolean wrapLines;
    private AppearanceStyle appearanceStyle;
    private float width;

    @Test
    public void happyPathFormatTest() throws IOException {
        textContent = new TextContent(List.of(new Paragraph("Sample text")));
        wrapLines = true;
        appearanceStyle = new AppearanceStyle(new Font(), 12);
        width = 100f;
        Assertions.assertDoesNotThrow(() -> formatter.format());
    }

    @Test
    public void emptyTextContentTest() throws IOException {
        textContent = null;
        Assertions.assertDoesNotThrow(() -> formatter.format());
    }

    @Test
    public void ioExceptionOnFormatTest() throws IOException {
        textContent = new TextContent(List.of(new Paragraph("Sample text")));
        // Configure the contents to throw an IOException when showText is called.
        PDAppearanceContentStream contents = new PDAppearanceContentStream(new PDAppearanceStream());
        Assertions.assertThrows(IOException.class, () -> formatter.format());
    }
}