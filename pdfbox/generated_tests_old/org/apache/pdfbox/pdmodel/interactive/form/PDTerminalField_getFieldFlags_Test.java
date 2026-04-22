package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary; // Ensure this import is correct
import org.apache.pdfbox.cos.COSObject; // Ensure this import is correct
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDTerminalField_getFieldFlags_Test {

    private PDTerminalField terminalField;
    private PDTerminalField parentField;

    @BeforeEach
    void setUp() {
        terminalField = mock(PDTerminalField.class);
        parentField = mock(PDTerminalField.class);
    }

    @Test
    void testGetFieldFlags_WithFieldFlagsSet() {
        // Arrange
        COSInteger fieldFlags = new COSInteger(5L, false); // Use long and boolean for COSInteger
        when(terminalField.getCOSObject()).thenReturn(mockCOSObject(fieldFlags));
        
        // Act
        int result = terminalField.getFieldFlags();
        
        // Assert
        assertEquals(5, result, "The field flags should return the correct value when set.");
    }

    @Test
    void testGetFieldFlags_WithNoFieldFlagsAndParentField() {
        // Arrange
        when(terminalField.getCOSObject()).thenReturn(mockCOSObject(null));
        when(terminalField.getParent()).thenReturn(parentField);
        when(parentField.getFieldFlags()).thenReturn(10);
        
        // Act
        int result = terminalField.getFieldFlags();
        
        // Assert
        assertEquals(10, result, "The field flags should return the parent's field flags when not set.");
    }

    @Test
    void testGetFieldFlags_WithNoFieldFlagsAndNoParentField() {
        // Arrange
        when(terminalField.getCOSObject()).thenReturn(mockCOSObject(null));
        when(terminalField.getParent()).thenReturn(null);
        
        // Act
        int result = terminalField.getFieldFlags();
        
        // Assert
        assertEquals(0, result, "The field flags should return 0 when neither set nor parent exists.");
    }

    private COSDictionary mockCOSObject(COSInteger fieldFlags) {
        COSDictionary cosDictionary = mock(COSDictionary.class);
        when(cosDictionary.getDictionaryObject(COSName.FF)).thenReturn(fieldFlags);
        return cosDictionary;
    }
}