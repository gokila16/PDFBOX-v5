package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PDButton_setValue_1_Test {

    private PDButtonMock pdButton;

    @BeforeEach
    void setUp() {
        pdButton = new PDButtonMock(new PDAcroForm()); // Assuming PDAcroForm is a valid constructor parameter
        pdButton.setExportValues(Arrays.asList("Option1", "Option2", "Option3"));
    }

    @Test
    void testSetValue_ValidIndex_ShouldUpdateValue() throws IOException {
        // Arrange
        int validIndex = 1; // This corresponds to "Option2"

        // Act
        pdButton.setValue(validIndex);

        // Assert
        assertEquals("Option2", pdButton.getCurrentValue(), "The current value should be updated to the valid index.");
    }

    @Test
    void testSetValue_InvalidIndex_NegativeValue_ShouldThrowException() {
        // Arrange
        int invalidIndex = -1;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdButton.setValue(invalidIndex);
        });

        assertEquals("index '-1' is not a valid index for the field MockButton, valid indices are from 0 to 2", exception.getMessage());
    }

    @Test
    void testSetValue_InvalidIndex_TooHigh_ShouldThrowException() {
        // Arrange
        int invalidIndex = 3; // Out of bounds for the current export values

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdButton.setValue(invalidIndex);
        });

        assertEquals("index '3' is not a valid index for the field MockButton, valid indices are from 0 to 2", exception.getMessage());
    }

    @Test
    void testSetValue_EmptyExportValues_ShouldThrowException() {
        // Arrange
        pdButton.setExportValues(Arrays.asList()); // Set export values to empty
        int invalidIndex = 0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdButton.setValue(invalidIndex);
        });

        assertEquals("index '0' is not a valid index for the field MockButton, valid indices are from 0 to -1", exception.getMessage());
    }

    // Mock class for PDButton
    private static class PDButtonMock extends PDButton {
        private String currentValue;

        public PDButtonMock(PDAcroForm acroForm) {
            super(acroForm); // Call the appropriate constructor
        }

        @Override
        public void setValue(int index) throws IOException {
            if (index < 0 || index >= getExportValues().size()) {
                throw new IllegalArgumentException("index '" + index + "' is not a valid index for the field " + getFullyQualifiedName() + ", valid indices are from 0 to " + (getExportValues().size() - 1));
            }
            currentValue = getExportValues().get(index);
        }

        public String getCurrentValue() {
            return currentValue;
        }

        @Override
        public String getFullyQualifiedName() {
            return "MockButton";
        }
    }
}