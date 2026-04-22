package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDPageLabelRange_setPrefix_Test {

    private PDPageLabelRange pageLabelRange;

    @BeforeEach
    void setUp() {
        pageLabelRange = new PDPageLabelRange();
    }

    @Test
    void testSetPrefix_WithValidPrefix_ShouldSetPrefix() {
        // Arrange
        String expectedPrefix = "Page ";

        // Act
        pageLabelRange.setPrefix(expectedPrefix);

        // Assert
        String actualPrefix = pageLabelRange.getPrefix(); // Assuming there's a getPrefix method
        assertEquals(expectedPrefix, actualPrefix, "The prefix should be set correctly.");
    }

    @Test
    void testSetPrefix_WithNull_ShouldUnsetPrefix() {
        // Arrange
        pageLabelRange.setPrefix("Initial Prefix"); // Set an initial prefix

        // Act
        pageLabelRange.setPrefix(null);

        // Assert
        String actualPrefix = pageLabelRange.getPrefix(); // Assuming there's a getPrefix method
        assertNull(actualPrefix, "The prefix should be unset when null is provided.");
    }
}