package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

class COSArray_getInt_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        // Initialize the COSArray with a mock implementation
        cosArray = mock(COSArray.class);
    }

    @Test
    void testGetInt_ReturnsDefaultValue_WhenIndexIsOutOfBounds() {
        // Arrange
        int outOfBoundsIndex = 5;
        int defaultValue = 10;
        when(cosArray.size()).thenReturn(3); // Size is less than the index

        // Act
        int result = cosArray.getInt(outOfBoundsIndex, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "Expected to return the default value when index is out of bounds.");
    }

    @Test
    void testGetInt_ReturnsCOSNumberValue_WhenIndexIsValid() {
        // Arrange
        int validIndex = 1;
        int expectedValue = 42;
        int defaultValue = 10;

        // Create a mock COSNumber
        COSNumber mockCOSNumber = mock(COSNumber.class);
        when(mockCOSNumber.intValue()).thenReturn(expectedValue);

        // Create a list of COSBase objects
        List<COSBase> mockObjects = new ArrayList<>();
        mockObjects.add(mock(COSNumber.class)); // COSNumber at index 0
        mockObjects.add(mockCOSNumber); // COSNumber at index 1

        // Mock the size and the behavior of the get method
        when(cosArray.size()).thenReturn(mockObjects.size());
        when(cosArray.get(validIndex)).thenReturn(mockObjects.get(validIndex)); // Return the mock COSNumber

        // Act
        int result = cosArray.getInt(validIndex, defaultValue);

        // Assert
        assertEquals(expectedValue, result, "Expected to return the COSNumber value at the valid index.");
    }

    @Test
    void testGetInt_ReturnsDefaultValue_WhenObjectIsNotCOSNumber() {
        // Arrange
        int validIndex = 0;
        int defaultValue = 10;

        // Create a list of objects with a non-COSNumber
        List<COSBase> mockObjects = new ArrayList<>();
        mockObjects.add(mock(COSBase.class)); // Invalid object at index 0

        // Mock the size and the behavior of the get method
        when(cosArray.size()).thenReturn(mockObjects.size());
        when(cosArray.get(validIndex)).thenReturn(mockObjects.get(validIndex)); // Return the invalid object

        // Act
        int result = cosArray.getInt(validIndex, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "Expected to return the default value when the object is not a COSNumber.");
    }
}