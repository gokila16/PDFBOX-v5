package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDNumberFormatDictionary_setLabelPositionToValue_Test {

    private PDNumberFormatDictionary pdNumberFormatDictionary;

    @BeforeEach
    void setUp() {
        pdNumberFormatDictionary = new PDNumberFormatDictionary();
    }

    @Test
    void testSetLabelPositionToValue_WithValidValue_SetsValueCorrectly() {
        // Arrange
        String validLabelPosition = "S";

        // Act
        pdNumberFormatDictionary.setLabelPositionToValue(validLabelPosition);

        // Assert
        String actualValue = pdNumberFormatDictionary.getCOSObject().getString("O");
        assertEquals(validLabelPosition, actualValue, "The label position should be set to the valid value 'S'.");
    }

    @Test
    void testSetLabelPositionToValue_WithNullValue_SetsValueToNull() {
        // Act
        pdNumberFormatDictionary.setLabelPositionToValue(null);

        // Assert
        String actualValue = pdNumberFormatDictionary.getCOSObject().getString("O");
        assertEquals(null, actualValue, "The label position should be set to null.");
    }

    @Test
    void testSetLabelPositionToValue_WithInvalidValue_ThrowsIllegalArgumentException() {
        // Arrange
        String invalidLabelPosition = "InvalidValue";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdNumberFormatDictionary.setLabelPositionToValue(invalidLabelPosition);
        });
        assertEquals("Value must be \"S\", or \"P\" (or null).", exception.getMessage());
    }

    @Test
    void testSetLabelPositionToValue_WithLabelSuffixValue_SetsValueCorrectly() {
        // Arrange
        String labelSuffixValue = "P";

        // Act
        pdNumberFormatDictionary.setLabelPositionToValue(labelSuffixValue);

        // Assert
        String actualValue = pdNumberFormatDictionary.getCOSObject().getString("O");
        assertEquals(labelSuffixValue, actualValue, "The label position should be set to the valid value 'P'.");
    }
}