package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class COSArray_setFloatArray_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        cosArray = new COSArray();
    }

    @Test
    void testSetFloatArray_WithValidArray_ShouldSetValuesCorrectly() {
        // Arrange
        float[] inputValues = {1.0f, 2.5f, 3.75f, 4.0f};

        // Act
        cosArray.setFloatArray(inputValues);

        // Assert
        float[] expectedValues = {1.0f, 2.5f, 3.75f, 4.0f};
        float[] actualValues = cosArray.toFloatArray(); // Assuming a method to retrieve float values
        assertArrayEquals(expectedValues, actualValues, "The COSArray should contain the same float values as the input array.");
    }

    @Test
    void testSetFloatArray_WithEmptyArray_ShouldClearContents() {
        // Arrange
        float[] inputValues = {};

        // Act
        cosArray.setFloatArray(inputValues);

        // Assert
        float[] actualValues = cosArray.toFloatArray(); // Assuming a method to retrieve float values
        assertArrayEquals(new float[0], actualValues, "The COSArray should be empty after setting an empty float array.");
    }

    @Test
    void testSetFloatArray_WithNegativeValues_ShouldSetValuesCorrectly() {
        // Arrange
        float[] inputValues = {-1.0f, -2.5f, -3.75f};

        // Act
        cosArray.setFloatArray(inputValues);

        // Assert
        float[] expectedValues = {-1.0f, -2.5f, -3.75f};
        float[] actualValues = cosArray.toFloatArray(); // Assuming a method to retrieve float values
        assertArrayEquals(expectedValues, actualValues, "The COSArray should contain the same negative float values as the input array.");
    }
}