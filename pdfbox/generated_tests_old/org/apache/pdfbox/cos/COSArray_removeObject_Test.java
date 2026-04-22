package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class COSArray_removeObject_Test {

    private COSArray cosArray;
    private COSBase objectToRemove;
    private COSBase nonExistentObject;

    @BeforeEach
    void setUp() {
        cosArray = new COSArray();
        objectToRemove = new COSInteger(1L, false); // Using long and boolean
        nonExistentObject = new COSInteger(2L, false); // Using long and boolean

        // Adding the object to remove to the COSArray
        cosArray.add(objectToRemove);
    }

    @Test
    void testRemoveExistingObject() {
        // Act
        boolean isRemoved = cosArray.removeObject(objectToRemove);

        // Assert
        assertTrue(isRemoved, "The object should have been removed successfully.");
        assertTrue(cosArray.size() == 0, "The COSArray should be empty after removal.");
    }

    @Test
    void testRemoveNonExistentObject() {
        // Act
        boolean isRemoved = cosArray.removeObject(nonExistentObject);

        // Assert
        assertFalse(isRemoved, "Removing a non-existent object should return false.");
    }

    @Test
    void testRemoveObjectWrappedInCOSObject() {
        // Arrange
        COSBase wrappedObject = new COSInteger(1L, false); // Using long and boolean
        cosArray.add(wrappedObject);

        // Act
        boolean isRemoved = cosArray.removeObject(objectToRemove);

        // Assert
        assertTrue(isRemoved, "The wrapped object should have been removed successfully.");
        assertTrue(cosArray.size() == 1, "The COSArray should contain one object after removal.");
    }
}