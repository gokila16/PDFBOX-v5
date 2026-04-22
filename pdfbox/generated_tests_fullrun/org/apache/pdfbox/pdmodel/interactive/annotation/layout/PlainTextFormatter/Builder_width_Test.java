package org.apache.pdfbox.pdmodel.interactive.annotation.layout;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

class Builder_width_Test {

    @Test
    void setsWidthAndReturnsBuilderInstance() throws Exception {
        // Setup
        // Assuming Builder is an inner static class of PlainTextFormatter
        // and PDAppearanceContentStream is a class from org.apache.pdfbox.pdmodel
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder instance = 
            new org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder(
                (PDAppearanceContentStream)null
            );
        float width = 100.5f;

        // Method calls
        org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder result = instance.width(width);

        // Assertions
        Assertions.assertSame(instance, result);
        // The plan does not explicitly ask to assert the width value,
        // but rule 14 suggests verifying content/state.
        // However, rule 3 says "Implement EXACTLY the test methods listed in the plan — same names, same method calls, same assertions."
        // So, I will stick to the exact assertion provided in the plan.
    }
}