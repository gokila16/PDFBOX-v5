package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

public class Builder_initialOffset_Test {

    @Test
    void initialOffset_positiveValues_returnsSelf() throws Exception {
        // Setup:
        PlainTextFormatter.Builder instance = new PlainTextFormatter.Builder((PDAppearanceContentStream) null);
        float horizontalOffset = 10.5f;
        float verticalOffset = 20.0f;

        // Method calls:
        PlainTextFormatter.Builder returnedBuilder = instance.initialOffset(horizontalOffset, verticalOffset);

        // Assertions:
        Assertions.assertSame(instance, returnedBuilder);
    }

    @Test
    void initialOffset_zeroValues_returnsSelf() throws Exception {
        // Setup:
        PlainTextFormatter.Builder instance = new PlainTextFormatter.Builder((PDAppearanceContentStream) null);
        float horizontalOffset = 0.0f;
        float verticalOffset = 0.0f;

        // Method calls:
        PlainTextFormatter.Builder returnedBuilder = instance.initialOffset(horizontalOffset, verticalOffset);

        // Assertions:
        Assertions.assertSame(instance, returnedBuilder);
    }

    @Test
    void initialOffset_negativeValues_returnsSelf() throws Exception {
        // Setup:
        PlainTextFormatter.Builder instance = new PlainTextFormatter.Builder((PDAppearanceContentStream) null);
        float horizontalOffset = -5.2f;
        float verticalOffset = -15.8f;

        // Method calls:
        PlainTextFormatter.Builder returnedBuilder = instance.initialOffset(horizontalOffset, verticalOffset);

        // Assertions:
        Assertions.assertSame(instance, returnedBuilder);
    }
}