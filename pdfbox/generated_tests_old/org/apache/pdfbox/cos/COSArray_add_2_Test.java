package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_add_2_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        cosArray = new COSArray();
    }

    @Test
    void testAddDirectObject() {
        // Create a COSInteger using a public method (if available)
        COSBase directObject = COSInteger.get(42); // Assuming a public static method exists
        cosArray.add(0, directObject);

        // Verify that the direct object is added correctly
        assertEquals(1, cosArray.size());
        assertEquals(directObject, cosArray.get(0));
    }

    @Test
    void testAddIndirectObject() {
        COSDictionary indirectObject = new COSDictionary();
        // Assuming there's a way to create a COSInteger
        COSBase keyObject = COSInteger.get(100); // Assuming a public static method exists
        indirectObject.setKey("key", keyObject);
        
        // Simulate the object being indirect
        indirectObject.setDirect(false);
        
        cosArray.add(0, indirectObject);

        // Verify that the indirect object is added correctly
        assertEquals(1, cosArray.size());
        assertEquals(indirectObject, cosArray.get(0));
    }

    @Test
    void testAddAtIndexWithPush() {
        // Create COSInteger objects using a public method (if available)
        COSBase firstObject = COSInteger.get(1); // Assuming a public static method exists
        COSBase secondObject = COSInteger.get(2); // Assuming a public static method exists
        cosArray.add(0, firstObject);
        cosArray.add(1, secondObject);

        // Add a new object at index 0, which should push the others to the right
        COSBase newObject = COSInteger.get(3); // Assuming a public static method exists
        cosArray.add(0, newObject);

        // Verify the order of objects in the array
        assertEquals(3, cosArray.size());
        assertEquals(newObject, cosArray.get(0));
        assertEquals(firstObject, cosArray.get(1));
        assertEquals(secondObject, cosArray.get(2));
    }
}