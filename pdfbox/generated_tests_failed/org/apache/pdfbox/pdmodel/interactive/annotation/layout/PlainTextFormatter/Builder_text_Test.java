package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

public class Builder_text_Test {

    @Test
    void setTextContentAndReturnBuilder() throws Exception {
        // Setup:
        // The Builder class is assumed to be an inner static class of PlainTextFormatter,
        // and PlainTextFormatter itself is located in the same package as this test class.
        // The constructor for Builder is assumed to accept a PDAppearanceContentStream.
        // The package name clashes with the class name PlainTextFormatter, requiring full qualification.
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.PlainTextFormatter.Builder instance = new org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.PlainTextFormatter.Builder((PDAppearanceContentStream) null);
        PlainText textContent = new PlainText("test");

        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.PlainTextFormatter.Builder resultBuilder = instance.text(textContent);

        // Assertions:
        Assertions.assertSame(instance, resultBuilder);
        // Verification of the internal 'textContent' field being set would typically require a public getter
        // or a build() method that exposes the state of the built object.
        // As per the plan, such an assertion is not included here because it would require
        // accessing internal state not exposed by public API in this context.
    }
}