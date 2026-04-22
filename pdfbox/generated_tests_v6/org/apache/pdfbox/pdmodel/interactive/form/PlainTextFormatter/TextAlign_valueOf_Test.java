package org.apache.pdfbox.pdmodel.interactive.form.PlainTextFormatter;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.Line;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.Paragraph;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.TextAttribute;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.Word;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextAlign_valueOf_Test {

    @Test
    public void testValueOfValidAlignment() throws Exception {
        int alignment = 1; // Assuming 1 corresponds to TextAlign.CENTER
        TextAlign result = TextAlign.valueOf(alignment);
        Assertions.assertEquals(TextAlign.CENTER, result);
    }

    @Test
    public void testValueOfInvalidAlignment() throws Exception {
        int alignment = -1; // Assuming -1 is an invalid alignment
        TextAlign result = TextAlign.valueOf(alignment);
        Assertions.assertEquals(TextAlign.LEFT, result);
    }

    @Test
    public void testValueOfNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> TextAlign.valueOf((Integer) null));
    }
}