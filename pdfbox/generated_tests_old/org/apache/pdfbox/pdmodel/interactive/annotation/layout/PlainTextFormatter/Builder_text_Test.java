package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class Builder_text_Test {

    @Test
    public void testBuilderInstantiation() {
        // Arrange & Act
        PlainTextFormatter.Builder builder = new PlainTextFormatter.Builder();

        // Assert
        assertNotNull(builder, "Builder should be instantiated successfully.");
    }
}