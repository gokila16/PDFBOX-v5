package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PDPageLabelRange_setStart_Test {

    @Test
    void testSetStart_ValidPositiveInteger() {
        // Arrange
        PDPageLabelRange pageLabelRange = new PDPageLabelRange();
        int validStartValue = 5;

        // Act
        pageLabelRange.setStart(validStartValue);

        // Assert
        // Assuming there is a method to get the start value for verification
        assertEquals(validStartValue, pageLabelRange.getStart(), "The start value should be set correctly.");
    }

    @Test
    void testSetStart_ZeroValue_ShouldThrowException() {
        // Arrange
        PDPageLabelRange pageLabelRange = new PDPageLabelRange();
        int invalidStartValue = 0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pageLabelRange.setStart(invalidStartValue);
        });

        assertEquals("The page numbering start value must be a positive integer", exception.getMessage());
    }

    @Test
    void testSetStart_NegativeValue_ShouldThrowException() {
        // Arrange
        PDPageLabelRange pageLabelRange = new PDPageLabelRange();
        int invalidStartValue = -3;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pageLabelRange.setStart(invalidStartValue);
        });

        assertEquals("The page numbering start value must be a positive integer", exception.getMessage());
    }
}