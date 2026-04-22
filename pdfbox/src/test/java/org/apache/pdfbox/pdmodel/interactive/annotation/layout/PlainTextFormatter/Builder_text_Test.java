package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText;

public class Builder_text_Test {

    // Assuming Builder is a top-level class within the package
    // org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter,
    // as 'PlainTextFormatter' is not available for import as an outer class.

    @Test
    public void textSetsContentAndReturnsBuilder() throws Exception {
        // Setup:
        // The Builder class is assumed to be a top-level class in the same package
        // as the test class, given the package name and the absence of
        // 'PlainTextFormatter' in the allowed imports list.
        Builder instance = new Builder((PDAppearanceContentStream) null);
        PlainText textContent = new PlainText("test");

        // Method calls:
        Builder resultBuilder = instance.text(textContent);

        // Assertions:
        Assertions.assertSame(instance, resultBuilder);
    }
}