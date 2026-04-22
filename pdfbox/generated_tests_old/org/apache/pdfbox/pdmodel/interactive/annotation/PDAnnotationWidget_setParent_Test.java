package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDAnnotationWidget_setParent_Test {

    private PDAnnotationWidget widgetAnnotation;
    private PDTerminalField parentField; // Changed to PDTerminalField

    @BeforeEach
    void setUp() {
        // Initialize the widget annotation and parent field with mock objects
        widgetAnnotation = new PDAnnotationWidget();
        parentField = new MockPDTerminalField(); // Using a mock subclass of PDTerminalField
        
        // Set up the COSObject for the widget annotation
        COSDictionary widgetDictionary = new COSDictionary();
        widgetAnnotation.setCOSObject(widgetDictionary);
        
        // Set up the COSObject for the parent field
        COSDictionary fieldDictionary = new COSDictionary();
        parentField.setCOSObject(fieldDictionary);
    }

    @Test
    void testSetParent_ValidField_SetsParentSuccessfully() {
        // Act
        widgetAnnotation.setParent(parentField);

        // Assert
        assertEquals(parentField.getCOSObject(), widgetAnnotation.getCOSObject().getItem(COSName.PARENT),
                "The parent field should be set correctly in the widget annotation.");
    }

    @Test
    void testSetParent_SameCOSObject_ThrowsIllegalArgumentException() {
        // Arrange
        PDTerminalField sameField = new MockPDTerminalField(); // Using a mock subclass of PDTerminalField
        sameField.setCOSObject(widgetAnnotation.getCOSObject()); // Same COS object as widget

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            widgetAnnotation.setParent(sameField);
        });

        assertEquals("setParent() is not to be called for a field that shares a dictionary with its only widget", 
                     exception.getMessage());
    }

    // Mock class for PDTerminalField
    private static class MockPDTerminalField extends PDTerminalField {
        // Implement necessary methods or leave empty if not needed
    }
}