package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Splitter_setSplitAtPage_Test {

    private final Splitter splitter = new Splitter();

    @Test
    void testSetSplitAtPage_ValidInput() {
        // Arrange
        int validSplitValue = 2;

        // Act
        splitter.setSplitAtPage(validSplitValue);

        // Assert
        // Since we cannot check the split length, we will just ensure no exception is thrown
        assertDoesNotThrow(() -> splitter.setSplitAtPage(validSplitValue), "No exception should be thrown for valid input.");
    }

    @Test
    void testSetSplitAtPage_ZeroInput() {
        // Arrange
        int invalidSplitValue = 0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            splitter.setSplitAtPage(invalidSplitValue);
        });
        assertEquals("Number of pages is smaller than one", exception.getMessage());
    }

    @Test
    void testSetSplitAtPage_NegativeInput() {
        // Arrange
        int invalidSplitValue = -1;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            splitter.setSplitAtPage(invalidSplitValue);
        });
        assertEquals("Number of pages is smaller than one", exception.getMessage());
    }

    // Additional test to check default behavior
    @Test
    void testSetSplitAtPage_DefaultBehavior() {
        // Arrange
        int defaultSplitValue = 1;

        // Act
        splitter.setSplitAtPage(defaultSplitValue);

        // Assert
        // Again, we cannot check the split length, so we will just ensure no exception is thrown
        assertDoesNotThrow(() -> splitter.setSplitAtPage(defaultSplitValue), "No exception should be thrown for default behavior.");
    }
}