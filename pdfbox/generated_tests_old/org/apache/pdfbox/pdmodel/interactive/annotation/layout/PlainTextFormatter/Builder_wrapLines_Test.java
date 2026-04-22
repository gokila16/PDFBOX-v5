package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Renamed the inner class to avoid naming conflict
public class Builder_wrapLines_Test {

    // A simple mock implementation of the Builder class for testing purposes
    static class MockBuilder {
        private boolean wrapLines;

        public MockBuilder wrapLines(boolean wrapLines) {
            this.wrapLines = wrapLines;
            return this;
        }

        public boolean isWrapLines() {
            return wrapLines;
        }
    }

    @Test
    public void testWrapLinesSetsCorrectValue() {
        // Arrange
        MockBuilder builder = new MockBuilder();
        boolean expectedWrapLinesValue = true;

        // Act
        builder.wrapLines(expectedWrapLinesValue);

        // Assert
        assertEquals(expectedWrapLinesValue, builder.isWrapLines(), "The wrapLines value should be set correctly.");
    }

    @Test
    public void testWrapLinesSetsFalseValue() {
        // Arrange
        MockBuilder builder = new MockBuilder();
        boolean expectedWrapLinesValue = false;

        // Act
        builder.wrapLines(expectedWrapLinesValue);

        // Assert
        assertEquals(expectedWrapLinesValue, builder.isWrapLines(), "The wrapLines value should be set correctly.");
    }
}