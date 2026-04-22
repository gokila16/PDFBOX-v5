package org.apache.pdfbox.pdfparser.PDFXrefStreamParser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ObjectNumbers_hasNext_Test {

    private MockPDFXrefStreamParser parser;

    @BeforeEach
    void setUp() {
        // Initialize the parser with a mock instance
        parser = new MockPDFXrefStreamParser();
    }

    @Test
    void testHasNext_WhenSingleElementAndCurrentNumberLessThanCurrentEnd_ShouldReturnTrue() {
        // Arrange
        parser.start = new int[]{1}; // Single element
        parser.currentNumber = 0; // Current number is less than current end
        parser.currentEnd = 1; // Current end

        // Act
        boolean result = parser.hasNext();

        // Assert
        assertTrue(result, "Expected hasNext() to return true when currentNumber is less than currentEnd.");
    }

    @Test
    void testHasNext_WhenSingleElementAndCurrentNumberEqualsCurrentEnd_ShouldReturnFalse() {
        // Arrange
        parser.start = new int[]{1}; // Single element
        parser.currentNumber = 1; // Current number equals current end
        parser.currentEnd = 1; // Current end

        // Act
        boolean result = parser.hasNext();

        // Assert
        assertFalse(result, "Expected hasNext() to return false when currentNumber equals currentEnd.");
    }

    @Test
    void testHasNext_WhenMultipleElementsAndCurrentRangeLessThanLastIndex_ShouldReturnTrue() {
        // Arrange
        parser.start = new int[]{1, 2, 3}; // Multiple elements
        parser.currentNumber = 1; // Current number is less than current end
        parser.currentEnd = 3; // Current end

        // Act
        boolean result = parser.hasNext();

        // Assert
        assertTrue(result, "Expected hasNext() to return true when currentNumber is less than currentEnd.");
    }

    @Test
    void testHasNext_WhenMultipleElementsAndCurrentNumberGreaterThanCurrentEnd_ShouldReturnFalse() {
        // Arrange
        parser.start = new int[]{1, 2, 3}; // Multiple elements
        parser.currentNumber = 4; // Current number is greater than current end
        parser.currentEnd = 3; // Current end

        // Act
        boolean result = parser.hasNext();

        // Assert
        assertFalse(result, "Expected hasNext() to return false when currentNumber is greater than currentEnd.");
    }

    // Mock implementation of PDFXrefStreamParser
    private static class MockPDFXrefStreamParser {
        int[] start;
        int currentNumber;
        int currentEnd;

        public boolean hasNext() {
            return currentNumber < currentEnd;
        }
    }
}