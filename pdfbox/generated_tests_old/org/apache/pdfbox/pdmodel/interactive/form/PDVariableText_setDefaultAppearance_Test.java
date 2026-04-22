package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDVariableText_setDefaultAppearance_Test {

    private PDVariableText variableText;

    // Simple subclass for testing purposes
    private static class TestPDVariableText extends PDVariableText {
        public TestPDVariableText(PDAcroForm acroForm, COSDictionary cosDictionary, PDNonTerminalField nonTerminalField) {
            super(acroForm, cosDictionary, nonTerminalField);
        }

        @Override
        protected void constructAppearances() {
            // Implementation can be empty for testing purposes
        }
    }

    @BeforeEach
    void setUp() {
        // Create a new COSDictionary and a mock PDAcroForm and PDNonTerminalField
        COSDictionary cosDictionary = new COSDictionary();
        PDAcroForm acroForm = new PDAcroForm(null); // Pass null or a mock object as needed
        PDNonTerminalField nonTerminalField = null; // Use null or a mock object as needed

        variableText = new TestPDVariableText(acroForm, cosDictionary, nonTerminalField);
    }

    @Test
    void testSetDefaultAppearance_WithValidValue() {
        // Arrange
        String appearanceValue = "/Helv 10 Tf 0 g";

        // Act
        variableText.setDefaultAppearance(appearanceValue);

        // Assert
        COSDictionary cosObject = variableText.getCOSObject();
        assertEquals(appearanceValue, cosObject.getString(COSName.DA));
    }

    @Test
    void testSetDefaultAppearance_WithNullValue() {
        // Arrange
        String appearanceValue = null;

        // Act
        variableText.setDefaultAppearance(appearanceValue);

        // Assert
        COSDictionary cosObject = variableText.getCOSObject();
        assertNull(cosObject.getString(COSName.DA));
    }
}