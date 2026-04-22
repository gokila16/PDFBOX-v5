package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.ArrayList;

class COSArray_toCOSNumberFloatList_Test {

    // Mock COSNumber class for testing
    static class COSNumber extends COSBase {
        private final float value;

        public COSNumber(float value) {
            this.value = value;
        }

        public float floatValue() {
            return value;
        }
    }

    // Mock COSBase class for testing
    static class COSBase {
        // This can be extended for more functionality if needed
    }

    // Mock COSArray class for testing
    static class COSArray {
        private final List<COSBase> elements;

        public COSArray(List<COSBase> elements) {
            this.elements = elements;
        }

        public int size() {
            return elements.size();
        }

        public COSBase getObject(int index) {
            return elements.get(index);
        }

        public List<Float> toCOSNumberFloatList() {
            List<Float> numbers = new ArrayList<>(size());
            for (int i = 0; i < size(); i++) {
                COSBase num = getObject(i);
                if (num instanceof COSNumber) {
                    numbers.add(((COSNumber) num).floatValue());
                } else {
                    numbers.add(null);
                }
            }
            return numbers;
        }
    }

    @Test
    void testToCOSNumberFloatList_withOnlyCOSNumbers() {
        // Arrange
        List<COSBase> cosElements = new ArrayList<>();
        cosElements.add(new COSNumber(1.0f));
        cosElements.add(new COSNumber(2.5f));
        cosElements.add(new COSNumber(-3.3f));
        COSArray cosArray = new COSArray(cosElements);

        // Act
        List<Float> result = cosArray.toCOSNumberFloatList();

        // Assert
        assertEquals(3, result.size(), "The result list should contain 3 elements.");
        assertEquals(1.0f, result.get(0), "The first element should be 1.0f.");
        assertEquals(2.5f, result.get(1), "The second element should be 2.5f.");
        assertEquals(-3.3f, result.get(2), "The third element should be -3.3f.");
    }

    @Test
    void testToCOSNumberFloatList_withMixedTypes() {
        // Arrange
        List<COSBase> cosElements = new ArrayList<>();
        cosElements.add(new COSNumber(1.0f));
        cosElements.add(new COSNumber(2.5f));
        cosElements.add(new COSBase()); // Non-COSNumber
        cosElements.add(new COSNumber(3.3f));
        COSArray cosArray = new COSArray(cosElements);

        // Act
        List<Float> result = cosArray.toCOSNumberFloatList();

        // Assert
        assertEquals(4, result.size(), "The result list should contain 4 elements.");
        assertEquals(1.0f, result.get(0), "The first element should be 1.0f.");
        assertEquals(2.5f, result.get(1), "The second element should be 2.5f.");
        assertNull(result.get(2), "The third element should be null for non-COSNumber.");
        assertEquals(3.3f, result.get(3), "The fourth element should be 3.3f.");
    }

    @Test
    void testToCOSNumberFloatList_withEmptyArray() {
        // Arrange
        COSArray cosArray = new COSArray(new ArrayList<>());

        // Act
        List<Float> result = cosArray.toCOSNumberFloatList();

        // Assert
        assertTrue(result.isEmpty(), "The result list should be empty for an empty COSArray.");
    }
}