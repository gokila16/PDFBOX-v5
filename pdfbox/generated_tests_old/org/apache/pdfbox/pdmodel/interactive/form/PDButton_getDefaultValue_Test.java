package org.apache.pdfbox.pdmodel.interactive.form;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDButton_getDefaultValue_Test {

    private PDButton pdButton;

    @BeforeEach
    void setUp() {
        pdButton = spy(new PDButton()); // Use a spy to call real methods
    }

    @Test
    void testGetDefaultValue_WithCOSName() {
        // Arrange
        COSName expectedCOSName = COSName.getPDFName("Default Value");
        when(pdButton.getInheritableAttribute(COSName.DV)).thenReturn(expectedCOSName);
        
        // Act
        String actualDefaultValue = pdButton.getDefaultValue();

        // Assert
        assertEquals("Default Value", actualDefaultValue, "The default value should match the expected COSName.");
    }

    @Test
    void testGetDefaultValue_WithNonCOSName() {
        // Arrange
        COSBase nonCOSNameValue = mock(COSBase.class);
        when(pdButton.getInheritableAttribute(COSName.DV)).thenReturn(nonCOSNameValue);
        
        // Act
        String actualDefaultValue = pdButton.getDefaultValue();

        // Assert
        assertEquals("", actualDefaultValue, "The default value should be an empty string when the value is not a COSName.");
    }

    @Test
    void testGetDefaultValue_WithNullValue() {
        // Arrange
        when(pdButton.getInheritableAttribute(COSName.DV)).thenReturn(null);
        
        // Act
        String actualDefaultValue = pdButton.getDefaultValue();

        // Assert
        assertEquals("", actualDefaultValue, "The default value should be an empty string when the value is null.");
    }
}