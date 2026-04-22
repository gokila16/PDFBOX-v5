package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class COSArray_indexOfObject_Test {

    @Test
    void testIndexOfObject_withExistingObject() {
        // Arrange
        COSArray cosArray = new COSArray();
        COSBase existingObject = new COSInteger(1L, false); // Use long and boolean
        cosArray.add(existingObject);
        cosArray.add(new COSInteger(2L, false)); // Another object for variety

        // Act
        int index = cosArray.indexOfObject(existingObject);

        // Assert
        assertEquals(0, index, "The index of the existing object should be 0.");
    }

    @Test
    void testIndexOfObject_withIndirectObject() {
        // Arrange
        COSArray cosArray = new COSArray();
        COSBase indirectObject = new COSInteger(3L, false); // Use long and boolean
        COSObject wrappedIndirectObject = new COSObject(indirectObject);
        cosArray.add(wrappedIndirectObject);

        // Act
        int index = cosArray.indexOfObject(indirectObject);

        // Assert
        assertEquals(0, index, "The index of the indirect object should be 0.");
    }

    @Test
    void testIndexOfObject_withNullObject() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(null);
        COSBase objectToFind = null;

        // Act
        int index = cosArray.indexOfObject(objectToFind);

        // Assert
        assertEquals(0, index, "The index of the null object should be 0.");
    }

    @Test
    void testIndexOfObject_withNonExistingObject() {
        // Arrange
        COSArray cosArray = new COSArray();
        COSBase objectNotInArray = new COSInteger(4L, false); // Use long and boolean
        cosArray.add(new COSInteger(5L, false)); // Add a different object

        // Act
        int index = cosArray.indexOfObject(objectNotInArray);

        // Assert
        assertEquals(-1, index, "The index of a non-existing object should be -1.");
    }

    @Test
    void testIndexOfObject_withMultipleObjects() {
        // Arrange
        COSArray cosArray = new COSArray();
        COSBase firstObject = new COSInteger(6L, false); // Use long and boolean
        COSBase secondObject = new COSInteger(7L, false); // Use long and boolean
        cosArray.add(firstObject);
        cosArray.add(secondObject);

        // Act
        int index = cosArray.indexOfObject(secondObject);

        // Assert
        assertEquals(1, index, "The index of the second object should be 1.");
    }
}