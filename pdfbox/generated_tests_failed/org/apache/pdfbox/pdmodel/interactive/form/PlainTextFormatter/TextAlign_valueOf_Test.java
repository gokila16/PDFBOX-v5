package org.apache.pdfbox.pdmodel.interactive.form.PlainTextFormatter;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.interactive.form.PlainText.TextAlign; // Corrected: Added missing import for TextAlign

class TextAlign_valueOf_Test {

    @Test
    void valueOfReturnsMatchingEnumWhenAlignmentMatches() throws Exception {
        // Setup: int alignment = 0;
        int alignment = 0;

        // Method calls: TextAlign result = TextAlign.valueOf(alignment);
        TextAlign result = TextAlign.valueOf(alignment);

        // Assertions: org.junit.jupiter.api.Assertions.assertSame(TextAlign.LEFT, result);
        Assertions.assertSame(TextAlign.LEFT, result);
    }

    @Test
    void valueOfReturnsLeftWhenAlignmentDoesNotMatchAnyEnum() throws Exception {
        // Setup: int alignment = 99;
        int alignment = 99;

        // Method calls: TextAlign result = TextAlign.valueOf(alignment);
        TextAlign result = TextAlign.valueOf(alignment);

        // Assertions: org.junit.jupiter.api.Assertions.assertSame(TextAlign.LEFT, result);
        Assertions.assertSame(TextAlign.LEFT, result);
    }
}