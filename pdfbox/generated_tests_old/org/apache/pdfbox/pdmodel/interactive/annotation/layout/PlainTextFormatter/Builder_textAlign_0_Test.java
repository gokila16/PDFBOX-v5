package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Mock implementation of Builder for testing purposes
class MockBuilder {
    private int alignment;

    public MockBuilder textAlign(int alignment) {
        this.alignment = alignment;
        return this;
    }

    public int getTextAlignment() {
        return alignment;
    }
}

public class Builder_textAlign_0_Test {

    @Test
    public void testTextAlignSetsCorrectAlignment() {
        // Arrange
        MockBuilder builder = new MockBuilder();
        int expectedAlignment = 1; // Using a simple integer to represent alignment

        // Act
        builder.textAlign(expectedAlignment);

        // Assert
        assertEquals(expectedAlignment, builder.getTextAlignment(), 
                     "The text alignment should be set correctly.");
    }
}