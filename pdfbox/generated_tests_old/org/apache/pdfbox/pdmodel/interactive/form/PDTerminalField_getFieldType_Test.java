package org.apache.pdfbox.pdmodel.interactive.form;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary; // Importing COSDictionary instead of COSObject
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDTerminalField_getFieldType_Test {

    private PDTerminalField terminalField;
    private PDNonTerminalField parentField; // Change to PDNonTerminalField

    @BeforeEach
    void setUp() {
        terminalField = mock(PDTerminalField.class);
        parentField = mock(PDNonTerminalField.class); // Mock the correct type
    }

    @Test
    void testGetFieldType_ReturnsFieldTypeFromCOSObject() {
        // Arrange
        when(terminalField.getCOSObject()).thenReturn(mockCOSDictionaryWithFieldType("Text"));
        
        // Act
        String fieldType = terminalField.getFieldType();
        
        // Assert
        assertEquals("Text", fieldType, "The field type should be 'Text' from the COS object.");
    }

    @Test
    void testGetFieldType_ReturnsFieldTypeFromParent() {
        // Arrange
        when(terminalField.getCOSObject()).thenReturn(mockCOSDictionaryWithFieldType(null));
        when(terminalField.getParent()).thenReturn(parentField);
        when(parentField.getFieldType()).thenReturn("Button");
        
        // Act
        String fieldType = terminalField.getFieldType();
        
        // Assert
        assertEquals("Button", fieldType, "The field type should be 'Button' from the parent field.");
    }

    @Test
    void testGetFieldType_ReturnsNullWhenNoFieldType() {
        // Arrange
        when(terminalField.getCOSObject()).thenReturn(mockCOSDictionaryWithFieldType(null));
        when(terminalField.getParent()).thenReturn(null);
        
        // Act
        String fieldType = terminalField.getFieldType();
        
        // Assert
        assertEquals(null, fieldType, "The field type should be null when no field type is available.");
    }

    private COSDictionary mockCOSDictionaryWithFieldType(String fieldType) {
        COSDictionary cosDictionary = mock(COSDictionary.class);
        when(cosDictionary.getNameAsString(COSName.FT)).thenReturn(fieldType);
        return cosDictionary;
    }
}