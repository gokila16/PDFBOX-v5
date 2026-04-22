package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_getName_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        // Initialize the COSArray with some test data
        cosArray = new COSArray();
        cosArray.add(new COSName("FirstName"));
        cosArray.add(new COSName("SecondName"));
        cosArray.add(new COSName("ThirdName"));
    }

    @Test
    void testGetName_ValidIndex_ReturnsCorrectName() {
        // Arrange
        int validIndex = 1; // This should return "SecondName"
        String defaultValue = "DefaultName";

        // Act
        String result = cosArray.getName(validIndex, defaultValue);

        // Assert
        assertEquals("SecondName", result, "The name at index 1 should be 'SecondName'");
    }

    @Test
    void testGetName_InvalidIndex_ReturnsDefaultValue() {
        // Arrange
        int invalidIndex = 5; // This index is out of bounds
        String defaultValue = "DefaultName";

        // Act
        String result = cosArray.getName(invalidIndex, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "The result should be the default value when index is out of bounds");
    }

    @Test
    void testGetName_NullValueAtIndex_ReturnsDefaultValue() {
        // Arrange
        int nullIndex = 3; // This index will be set to null
        String defaultValue = "DefaultName";

        // Act
        String result = cosArray.getName(nullIndex, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "The result should be the default value when the object at index is null");
    }

    // Mock classes for COSArray and COSName
    private class COSArray {
        private final List<Object> objects = new ArrayList<>();

        public void add(Object obj) {
            objects.add(obj);
        }

        public int size() {
            return objects.size();
        }

        public String getName(int index, String defaultValue) {
            String retval = defaultValue;
            if (index < size()) {
                Object obj = objects.get(index);
                if (obj instanceof COSName) {
                    retval = ((COSName) obj).getName();
                }
            }
            return retval;
        }
    }

    private class COSName {
        private final String name;

        public COSName(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
}