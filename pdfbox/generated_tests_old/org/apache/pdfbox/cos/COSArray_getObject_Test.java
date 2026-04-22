package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSArray_getObject_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        // Initialize the COSArray with some test data
        List<COSBase> testObjects = new ArrayList<>();
        testObjects.add(COSInteger.get(1L)); // Use the public static method to create COSInteger
        testObjects.add(COSNull.NULL); // Use the singleton instance of COSNull
        testObjects.add(new COSString("Test String")); // COSObject containing a string
        testObjects.add(COSInteger.get(2L)); // Use the public static method to create COSInteger

        cosArray = new COSArray(testObjects);
    }

    @Test
    void testGetObject_ReturnsDereferencedObject() {
        // Test retrieving a COSObject that contains an integer
        COSBase result = cosArray.getObject(0);
        assertEquals(COSInteger.get(1L), result, "Expected to retrieve the COSInteger object.");

        // Test retrieving a COSObject that contains a string
        result = cosArray.getObject(2);
        assertEquals(new COSString("Test String"), result, "Expected to retrieve the COSString object.");
    }

    @Test
    void testGetObject_ReturnsNullForCOSNull() {
        // Test retrieving a COSNull object
        COSBase result = cosArray.getObject(1);
        assertNull(result, "Expected to retrieve null for COSNull object.");
    }

    @Test
    void testGetObject_ReturnsDereferencedNestedCOSObject() {
        // Test retrieving a nested COSObject
        COSBase result = cosArray.getObject(3);
        assertEquals(COSInteger.get(2L), result, "Expected to retrieve the inner COSInteger object from nested COSObject.");
    }
}