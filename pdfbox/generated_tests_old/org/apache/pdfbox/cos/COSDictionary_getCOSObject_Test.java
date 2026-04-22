package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_getCOSObject_Test {

    private COSDictionary cosDictionary;
    private COSName existingKey;
    private COSName nonExistingKey;
    private COSObject expectedCOSObject;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
        existingKey = COSName.getPDFName("ExistingKey");
        nonExistingKey = COSName.getPDFName("NonExistingKey");
        
        // Create a COSObject with a valid COSBase instance
        COSBase cosBase = new COSInteger(1L); // Use long value for COSInteger
        expectedCOSObject = new COSObject(cosBase);
        cosDictionary.setItem(existingKey, expectedCOSObject);
    }

    @Test
    void testGetCOSObject_ReturnsCOSObject_WhenKeyExists() {
        // Act
        COSObject actualCOSObject = cosDictionary.getCOSObject(existingKey);
        
        // Assert
        assertEquals(expectedCOSObject, actualCOSObject, "The COSObject returned should match the expected COSObject.");
    }

    @Test
    void testGetCOSObject_ReturnsNull_WhenKeyDoesNotExist() {
        // Act
        COSObject actualCOSObject = cosDictionary.getCOSObject(nonExistingKey);
        
        // Assert
        assertNull(actualCOSObject, "The COSObject returned should be null when the key does not exist.");
    }

    @Test
    void testGetCOSObject_ReturnsNull_WhenKeyIsNotCOSObject() {
        // Arrange: Add a non-COSObject item to the dictionary
        COSBase nonCOSObject = new COSString("Not a COSObject"); // Using COSString as a non-COSObject
        cosDictionary.setItem(existingKey, nonCOSObject);
        
        // Act
        COSObject actualCOSObject = cosDictionary.getCOSObject(existingKey);
        
        // Assert
        assertNull(actualCOSObject, "The COSObject returned should be null when the item is not a COSObject.");
    }
}