package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

class Builder_textAlign_0_Test { // Corrected class name as per constraint 1

    @Test
    void successfulTextAlignReturnsSelf() throws Exception {
        // Setup:
        // The test class is in package 'org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter'.
        // The PlainTextFormatter class (which contains the Builder inner class) is likely in the parent package
        // 'org.apache.pdfbox.pdmodel.interactive.annotation.layout'.
        // Therefore, to reference PlainTextFormatter.Builder, its fully qualified name must be used.
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder instance = 
            new org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder((PDAppearanceContentStream) null); // Cast null as per constraint 7

        int alignment = 0; // Assuming 0 is a valid alignment value for TextAlign.valueOf

        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder result = instance.textAlign(alignment);

        // Assertions:
        Assertions.assertSame(instance, result);
    }

    @Test
    void textAlignWithInvalidAlignmentThrowsException() throws Exception {
        // Setup:
        // The test class is in package 'org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter'.
        // The PlainTextFormatter class (which contains the Builder inner class) is likely in the parent package
        // 'org.apache.pdfbox.pdmodel.interactive.annotation.layout'.
        // Therefore, to reference PlainTextFormatter.Builder, its fully qualified name must be used.
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder instance = 
            new org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder((PDAppearanceContentStream) null); // Cast null as per constraint 7

        int alignment = -1; // Assuming -1 is an invalid alignment value that causes TextAlign.valueOf to throw an exception

        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.textAlign(alignment));
        // Assertions:
        // The assertThrows itself verifies the exception propagation.
    }
}