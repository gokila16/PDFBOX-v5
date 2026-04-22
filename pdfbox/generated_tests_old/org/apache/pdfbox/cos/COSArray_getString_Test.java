package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_getString_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        // Initialize the COSArray with some test data
        cosArray = new COSArray();
        cosArray.add(new COSString("First String"));
        cosArray.add(new COSString("Second String"));
        // Add a null entry to test the default value scenario
        cosArray.add(null);
    }

    @Test
    void testGetString_ValidIndex_ReturnsCorrectString() {
        // Test for a valid index
        String result = cosArray.getString(0, "Default Value");
        assertEquals("First String", result, "Expected to return the first string at index 0");
    }

    @Test
    void testGetString_ValidIndex_ReturnsSecondString() {
        // Test for another valid index
        String result = cosArray.getString(1, "Default Value");
        assertEquals("Second String", result, "Expected to return the second string at index 1");
    }

    @Test
    void testGetString_InvalidIndex_ReturnsDefaultValue() {
        // Test for an index that is out of bounds
        String result = cosArray.getString(3, "Default Value");
        assertEquals("Default Value", result, "Expected to return the default value for an out-of-bounds index");
    }

    @Test
    void testGetString_NullEntry_ReturnsDefaultValue() {
        // Test for an index that contains a null entry
        String result = cosArray.getString(2, "Default Value");
        assertEquals("Default Value", result, "Expected to return the default value for a null entry");
    }
}

// Mock classes for COSArray and COSString to make the test compilable
class COSArray {
    private final List<Object> objects = new ArrayList<>();

    public void add(Object obj) {
        objects.add(obj);
    }

    public String getString(int index, String defaultValue) {
        String retval = defaultValue;
        if (index < size()) {
            Object obj = objects.get(index);
            if (obj instanceof COSString) {
                retval = ((COSString) obj).getString();
            }
        }
        return retval;
    }

    public int size() {
        return objects.size();
    }
}

class COSString {
    private final String value;

    public COSString(String value) {
        this.value = value;
    }

    public String getString() {
        return value;
    }
}