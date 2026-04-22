package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Line;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Paragraph;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.TextAttribute;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Word;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.TextAlign; // Added import for TextAlign
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextAlign_valueOf_Test {

    @Test
    public void testValueOfValidAlignment() throws Exception {
        Assertions.assertEquals(TextAlign.CENTER, TextAlign.valueOf(1));
    }

    @Test
    public void testValueOfDefaultAlignment() throws Exception {
        Assertions.assertEquals(TextAlign.LEFT, TextAlign.valueOf(-1));
    }

    @Test
    public void testValueOfInvalidAlignment() throws Exception {
        Assertions.assertEquals(TextAlign.LEFT, TextAlign.valueOf(999));
    }
}