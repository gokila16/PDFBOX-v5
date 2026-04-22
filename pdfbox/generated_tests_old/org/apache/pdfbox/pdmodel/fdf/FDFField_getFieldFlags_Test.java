package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSInteger; // Use COSInteger instead of COSNumber
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FDFField_getFieldFlags_Test {

    private FDFField fdfField;

    @BeforeEach
    void setUp() {
        fdfField = new FDFField(); // Assuming a default constructor is available
    }

    @Test
    void testGetFieldFlags_WhenFieldFlagsPresent_ShouldReturnCorrectValue() {
        // Arrange
        int expectedFieldFlags = 3; // Example field flags value
        // Assuming there is a method to set field flags directly
        fdfField.setFieldFlags(COSInteger.get(expectedFieldFlags)); // Hypothetical method

        // Act
        Integer actualFieldFlags = fdfField.getFieldFlags();

        // Assert
        assertEquals(expectedFieldFlags, actualFieldFlags, "The field flags should match the expected value.");
    }

    @Test
    void testGetFieldFlags_WhenFieldFlagsNotPresent_ShouldReturnNull() {
        // Arrange
        // No field flags set

        // Act
        Integer actualFieldFlags = fdfField.getFieldFlags();

        // Assert
        assertNull(actualFieldFlags, "The field flags should be null when not present.");
    }
}