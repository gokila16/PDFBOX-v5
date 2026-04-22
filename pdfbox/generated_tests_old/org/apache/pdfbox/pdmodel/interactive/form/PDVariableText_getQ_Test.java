package org.apache.pdfbox.pdmodel.interactive.form;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDVariableText_getQ_Test {

    private PDVariableText pdVariableText;

    @BeforeEach
    void setUp() {
        // Create an instance of PDVariableText
        pdVariableText = new PDVariableText();
    }

    @Test
    void testGetQ_ReturnsDefaultValueWhenNoAttributeSet() {
        // Act
        int result = pdVariableText.getQ();

        // Assert
        assertEquals(0, result, "Expected default quadding value to be 0 when no attribute is set.");
    }

    @Test
    void testGetQ_ReturnsLeftJustification() {
        // Arrange
        pdVariableText.setQ(0); // Assuming setQ is a method to set the justification

        // Act
        int result = pdVariableText.getQ();

        // Assert
        assertEquals(0, result, "Expected quadding value to be 0 for left justification.");
    }

    @Test
    void testGetQ_ReturnsCenteredJustification() {
        // Arrange
        pdVariableText.setQ(1); // Assuming setQ is a method to set the justification

        // Act
        int result = pdVariableText.getQ();

        // Assert
        assertEquals(1, result, "Expected quadding value to be 1 for centered justification.");
    }

    @Test
    void testGetQ_ReturnsRightJustification() {
        // Arrange
        pdVariableText.setQ(2); // Assuming setQ is a method to set the justification

        // Act
        int result = pdVariableText.getQ();

        // Assert
        assertEquals(2, result, "Expected quadding value to be 2 for right justification.");
    }
}