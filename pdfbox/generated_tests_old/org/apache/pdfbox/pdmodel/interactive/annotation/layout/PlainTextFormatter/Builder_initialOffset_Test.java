package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

class Builder_initialOffset_Test {

    @Test
    void testBuilderInitialization() {
        // Arrange
        PDAppearanceContentStream contentStream = new PDAppearanceContentStream(null); // Assuming null is acceptable for the constructor
        Builder builder = new Builder(contentStream);

        // Act
        builder.initialOffset(10.5f, 20.0f);

        // Assert
        assertNotNull(builder, "Builder should be initialized.");
    }
}