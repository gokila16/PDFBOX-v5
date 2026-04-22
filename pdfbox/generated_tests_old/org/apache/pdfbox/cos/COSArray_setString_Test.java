package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSArray_setString_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        cosArray = new COSArray();
    }

    @Test
    void testSetString_WithValidString_ShouldSetValueAtIndex() {
        // Arrange
        int index = 0;
        String valueToSet = "Test String";
        
        // Ensure the array has at least one element
        cosArray.add(new COSString("Initial Value")); // Add an initial value

        // Act
        cosArray.setString(index, valueToSet);

        // Assert
        COSString cosString = (COSString) cosArray.get(index);
        assertEquals(valueToSet, cosString.toString()); // Assuming toString() returns the string value
    }

    @Test
    void testSetString_WithNullString_ShouldSetNullAtIndex() {
        // Arrange
        int index = 1;

        // Ensure the array has at least two elements
        cosArray.add(new COSString("Initial Value")); // Add an initial value
        cosArray.add(new COSString("Another Value")); // Add another value

        // Act
        cosArray.setString(index, null);

        // Assert
        assertNull(cosArray.get(index));
    }

    @Test
    void testSetString_WithEmptyString_ShouldSetEmptyStringAtIndex() {
        // Arrange
        int index = 2;
        String emptyString = "";

        // Ensure the array has at least three elements
        cosArray.add(new COSString("Initial Value")); // Add an initial value
        cosArray.add(new COSString("Another Value")); // Add another value
        cosArray.add(new COSString("Third Value")); // Add a third value

        // Act
        cosArray.setString(index, emptyString);

        // Assert
        COSString cosString = (COSString) cosArray.get(index);
        assertEquals(emptyString, cosString.toString()); // Assuming toString() returns the string value
    }
}