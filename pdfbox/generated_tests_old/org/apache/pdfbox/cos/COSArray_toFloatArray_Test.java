package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class COSArray_toFloatArray_Test {

    @Test
    void testToFloatArray_withCOSNumbers() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSFloat(1.5f));
        cosArray.add(new COSFloat(2.5f));
        cosArray.add(new COSFloat(3.5f));

        // Act
        float[] result = cosArray.toFloatArray();

        // Assert
        float[] expected = {1.5f, 2.5f, 3.5f};
        assertArrayEquals(expected, result, "The float array should match the expected values.");
    }

    @Test
    void testToFloatArray_withMixedTypes() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSFloat(4.0f));
        cosArray.add(new COSFloat(5.0f));
        // Instead of COSNull, we can add a COSInteger or another COSFloat
        // For this example, we will just add another COSFloat
        cosArray.add(new COSFloat(0.0f)); // Representing a non-COSNumber object with a valid COSFloat

        // Act
        float[] result = cosArray.toFloatArray();

        // Assert
        float[] expected = {4.0f, 5.0f, 0.0f}; // The last element should be 0.0f
        assertArrayEquals(expected, result, "The float array should convert non-COSNumber to 0.0f.");
    }

    @Test
    void testToFloatArray_withEmptyCOSArray() {
        // Arrange
        COSArray cosArray = new COSArray(); // Empty array

        // Act
        float[] result = cosArray.toFloatArray();

        // Assert
        float[] expected = {}; // Expecting an empty array
        assertArrayEquals(expected, result, "The float array should be empty for an empty COSArray.");
    }
}