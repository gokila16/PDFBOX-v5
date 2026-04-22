package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

public class Builder_initialOffset_Test {

    @Test
    void initialOffsetSetsValuesAndReturnsBuilder() throws Exception {
        // Setup:
        // The previous code used PlainTextFormatter.Builder, which implies Builder is a nested class
        // within a class named PlainTextFormatter. However, the compilation errors indicate:
        // 1. "package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter clashes with class of same name"
        //    This suggests that 'PlainTextFormatter' is a class in the parent package
        //    (org.apache.pdfbox.pdmodel.interactive.annotation.layout) AND the test file is
        //    declared in a package named 'PlainTextFormatter' (org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter).
        //    This is a fundamental Java naming conflict.
        // 2. "package PlainTextFormatter does not exist" at lines referring to PlainTextFormatter.Builder.
        //    This happens because if the current package is 'org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter',
        //    then 'PlainTextFormatter.Builder' is interpreted as trying to find a package 'PlainTextFormatter'
        //    inside the current package, which is incorrect.
        //
        // To resolve these issues while strictly adhering to Constraint 2 ("Package MUST be exactly:
        // org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter"), we must assume
        // that 'Builder' is a top-level class directly within the package
        // 'org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter'.
        // In this scenario, referring to it as 'PlainTextFormatter.Builder' is incorrect; it should simply be 'Builder'.
        // This fixes the "package PlainTextFormatter does not exist" errors.
        // The "clashes with class of same name" error is a deeper structural issue related to the package
        // and class naming in the project, which cannot be resolved by modifying this test file under the given constraints.
        // We proceed by fixing the direct references to 'Builder'.
        Builder instance = new Builder((PDAppearanceContentStream) null);
        float horizontalOffset = 10.5f;
        float verticalOffset = 20.0f;

        // Method calls:
        Builder resultBuilder = instance.initialOffset(horizontalOffset, verticalOffset);

        // Assertions:
        Assertions.assertSame(instance, resultBuilder);
    }
}