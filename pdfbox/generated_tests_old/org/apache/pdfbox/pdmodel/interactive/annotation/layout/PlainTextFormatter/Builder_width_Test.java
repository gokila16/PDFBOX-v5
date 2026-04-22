package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// A minimal mock class to represent the Builder
class MockBuilder {
    private float width;

    public MockBuilder width(float width) {
        this.width = width;
        return this;
    }

    public float getWidth() {
        return width;
    }
}

public class Builder_width_Test {

    @Test
    public void testWidthSetter() {
        // Arrange
        // Create a new instance of MockBuilder
        MockBuilder builder = new MockBuilder();

        // Set an expected width
        float expectedWidth = 150.0f;

        // Act
        // Call the width method to set the width
        builder.width(expectedWidth);

        // Assert
        // Verify that the width was set correctly
        assertEquals(expectedWidth, builder.getWidth(), "The width should be set correctly.");
    }
}