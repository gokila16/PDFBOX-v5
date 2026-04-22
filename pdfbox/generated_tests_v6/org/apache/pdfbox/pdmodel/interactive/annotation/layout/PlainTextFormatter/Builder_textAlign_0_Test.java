package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import java.io.IOException;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Line;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Paragraph;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.TextAttribute;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText.Word;

class Builder_textAlign_0_Test {

    @Test
    void testTextAlignValidInput() throws IOException, URISyntaxException {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        int alignment = 1; // Example valid alignment
        TextAlign expectedTextAlign = TextAlign.valueOf(alignment);
        Assertions.assertEquals(expectedTextAlign, instance.textAlign(alignment).getTextAlignment());
    }

    @Test
    void testTextAlignEdgeCase() throws IOException, URISyntaxException {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        int alignment = 0; // Example edge case alignment
        TextAlign expectedTextAlign = TextAlign.valueOf(alignment);
        Assertions.assertEquals(expectedTextAlign, instance.textAlign(alignment).getTextAlignment());
    }

    @Test
    void testTextAlignInvalidInput() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        int invalidAlignment = -1; // Example invalid alignment
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.textAlign(invalidAlignment));
    }
}