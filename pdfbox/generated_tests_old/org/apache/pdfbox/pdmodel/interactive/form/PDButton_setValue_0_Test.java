package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PDButton_setValue_0_Test {

    private PDButtonMock pdButton;

    @BeforeEach
    void setUp() {
        pdButton = new PDButtonMock();
        pdButton.setExportValues(Arrays.asList("Option1", "Option2", "Option3"));
    }

    @Test
    void testSetValue_ValidOption_UpdatesValue() throws IOException {
        // Arrange
        String validOption = "Option2";

        // Act
        pdButton.setValue(validOption);

        // Assert
        assertEquals(validOption, pdButton.getSelectedValue(), "The selected value should be updated to the valid option.");
    }

    @Test
    void testSetValue_EmptyExportValues_UpdatesByValue() throws IOException {
        // Arrange
        pdButton.setExportValues(Arrays.asList()); // Clear export values
        String valueToSet = "SomeValue";

        // Act
        pdButton.setValue(valueToSet);

        // Assert
        assertEquals(valueToSet, pdButton.getSelectedValue(), "The selected value should be updated to the provided value when no export values are present.");
    }

    @Test
    void testSetValue_InvalidOption_ThrowsException() {
        // Arrange
        String invalidOption = "InvalidOption";

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pdButton.setValue(invalidOption);
        });

        assertEquals("The value is not a valid option.", exception.getMessage(), "An IllegalArgumentException should be thrown for an invalid option.");
    }

    // Mock class for PDButton
    private static class PDButtonMock extends PDButton {
        private String selectedValue;
        private List<String> exportValues;

        public PDButtonMock() {
            super(null); // Call the constructor with a null PDAcroForm
        }

        @Override
        public void setValue(String value) throws IOException {
            if (exportValues != null && !exportValues.contains(value)) {
                throw new IllegalArgumentException("The value is not a valid option.");
            }
            this.selectedValue = value;
        }

        public String getSelectedValue() {
            return selectedValue;
        }

        public void setExportValues(List<String> exportValues) {
            this.exportValues = exportValues;
        }
    }
}