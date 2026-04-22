package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.Line;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.Paragraph;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.TextAttribute;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PlainTextFormatter_format_Test {

    @Test
    void happyPathFormatTest() throws IOException {
        // Setup
        List<Paragraph> textContent = List.of(new Paragraph("Sample text"));
        boolean wrapLines = true;
        TextAttribute appearanceStyle = new TextAttribute((Object) null, (Object) null); // Cast nulls
        float width = 100f;
        float horizontalOffset = 10f;
        float verticalOffset = 20f;
        PDAppearanceContentStream contents = new PDAppearanceContentStream((Object) null); // Cast null
        
        // Assuming formatter is an instance of the class containing the format method
        PlainTextFormatter formatter = new PlainTextFormatter(textContent, wrapLines, appearanceStyle, width, horizontalOffset, verticalOffset, contents);
        
        // Method call
        formatter.format();
        
        // Assertions
        Assertions.assertTrue(contents.getCurrentPosition() > 0); // Check that content has been written.
    }

    @Test
    void emptyTextContentFormatTest() throws IOException {
        // Setup
        List<Paragraph> textContent = List.of(); // Changed from null to an empty list
        boolean wrapLines = true;
        TextAttribute appearanceStyle = new TextAttribute((Object) null, (Object) null); // Cast nulls
        float width = 100f;
        float horizontalOffset = 10f;
        float verticalOffset = 20f;
        PDAppearanceContentStream contents = new PDAppearanceContentStream((Object) null); // Cast null
        
        // Assuming formatter is an instance of the class containing the format method
        PlainTextFormatter formatter = new PlainTextFormatter(textContent, wrapLines, appearanceStyle, width, horizontalOffset, verticalOffset, contents);
        
        // Method call
        formatter.format();
        
        // Assertions
        Assertions.assertEquals(0, contents.getCurrentPosition()); // Check that no content has been written.
    }

    @Test
    void ioExceptionOnFormatTest() throws IOException {
        // Setup
        List<Paragraph> textContent = List.of(new Paragraph("Sample text"));
        boolean wrapLines = true;
        TextAttribute appearanceStyle = new TextAttribute((Object) null, (Object) null); // Cast nulls
        float width = 100f;
        float horizontalOffset = 10f;
        float verticalOffset = 20f;
        PDAppearanceContentStream contents = new PDAppearanceContentStream((Object) null); // Cast null
        
        // Assuming formatter is an instance of the class containing the format method
        PlainTextFormatter formatter = new PlainTextFormatter(textContent, wrapLines, appearanceStyle, width, horizontalOffset, verticalOffset, contents);
        
        // Method call
        Assertions.assertThrows(IOException.class, () -> formatter.format());
    }
}