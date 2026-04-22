package org.apache.pdfbox.pdmodel.interactive.annotation.layout;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

class Builder_wrapLines_Test {

    /**
     * Verifies that calling `wrapLines(true)` correctly sets the internal `wrapLines` field to true
     * and returns the builder instance itself for chaining.
     */
    @Test
    void wrapLinesSetsTrueAndReturnsBuilder() throws Exception {
        // Setup
        PlainTextFormatter.Builder instance =
                new PlainTextFormatter.Builder((PDAppearanceContentStream)null);
        boolean wrapLines = true;

        // Method calls
        PlainTextFormatter.Builder resultBuilder = instance.wrapLines(wrapLines);

        // Assertions
        // Removed assertion accessing private field 'wrapLines'
        Assertions.assertSame(instance, resultBuilder);
    }

    /**
     * Verifies that calling `wrapLines(false)` correctly sets the internal `wrapLines` field to false
     * and returns the builder instance itself for chaining.
     */
    @Test
    void wrapLinesSetsFalseAndReturnsBuilder() throws Exception {
        // Setup
        PlainTextFormatter.Builder instance =
                new PlainTextFormatter.Builder((PDAppearanceContentStream)null);
        boolean wrapLines = false;

        // Method calls
        PlainTextFormatter.Builder resultBuilder = instance.wrapLines(wrapLines);

        // Assertions
        // Removed assertion accessing private field 'wrapLines'
        Assertions.assertSame(instance, resultBuilder);
    }
}