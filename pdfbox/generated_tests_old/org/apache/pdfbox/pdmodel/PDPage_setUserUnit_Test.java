package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDPage_setUserUnit_Test {

    private PDPage testPage;

    @BeforeEach
    void setUp() {
        testPage = new PDPage();
    }

    @Test
    void testSetUserUnit_ValidPositiveValue() {
        // Arrange
        float expectedUserUnit = 1.0f;

        // Act
        testPage.setUserUnit(expectedUserUnit);

        // Assert
        assertEquals(expectedUserUnit, testPage.getCOSObject().getFloat(COSName.USER_UNIT), 
                     "The user unit should be set to the expected positive value.");
    }

    @Test
    void testSetUserUnit_ZeroValue_ShouldThrowException() {
        // Arrange
        float invalidUserUnit = 0.0f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            testPage.setUserUnit(invalidUserUnit);
        });

        assertEquals("User unit must be positive", exception.getMessage(), 
                     "Setting user unit to zero should throw an IllegalArgumentException with the correct message.");
    }

    @Test
    void testSetUserUnit_NegativeValue_ShouldThrowException() {
        // Arrange
        float invalidUserUnit = -1.0f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            testPage.setUserUnit(invalidUserUnit);
        });

        assertEquals("User unit must be positive", exception.getMessage(), 
                     "Setting user unit to a negative value should throw an IllegalArgumentException with the correct message.");
    }
}