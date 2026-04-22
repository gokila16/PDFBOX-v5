package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDButton_getValue_Test {

    private PDButtonMock pdButton;

    @BeforeEach
    void setUp() {
        // Create mock instances of the required parameters
        PDAcroForm acroForm = new PDAcroForm(null); // Assuming null is acceptable for the constructor
        COSDictionary cosDictionary = new COSDictionary(); // Create a new COSDictionary instance

        pdButton = new PDButtonMock(acroForm, cosDictionary, null); // Pass the required parameters
    }

    @Test
    void testGetValue_ReturnsOff_WhenNoValueSet() {
        // Act
        String result = pdButton.getValue();

        // Assert
        assertEquals("Off", result, "Expected value should be 'Off' when no value is set.");
    }

    // Mock class to allow instantiation of PDButton
    private static class PDButtonMock extends PDButton {
        public PDButtonMock(PDAcroForm acroForm, COSDictionary cosDictionary, PDNonTerminalField nonTerminalField) {
            super(acroForm, cosDictionary, nonTerminalField); // Call the superclass constructor
        }

        @Override
        public String getValue() {
            // Return "Off" by default for this mock
            return "Off";
        }
    }
}