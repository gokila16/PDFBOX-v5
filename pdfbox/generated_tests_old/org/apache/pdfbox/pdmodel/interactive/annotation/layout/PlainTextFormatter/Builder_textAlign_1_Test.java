package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class Builder_textAlign_1_Test {

    @Test
    void testTextAlignMethodExists() {
        // Arrange
        PlainTextFormatter.Builder builder = new PlainTextFormatter.Builder();

        // Act
        PlainTextFormatter.Builder result = builder.textAlign(null); // Passing null to avoid needing TextAlign

        // Assert
        assertNotNull(result, "The textAlign method should return a Builder instance.");
    }
}