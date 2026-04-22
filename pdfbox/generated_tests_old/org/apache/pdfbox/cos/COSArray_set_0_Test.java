package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class COSArray_set_0_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        // Initialize the COSArray for testing
        cosArray = new COSArray();
    }

    @Test
    void testSetWithNullObject() {
        // Set a null object at index 0
        cosArray.set(0, null);

        // Verify that the object at index 0 is null
        assertNull(cosArray.get(0), "The object at index 0 should be null after setting a null object.");
    }

    @Test
    void testSetWithValidObject() {
        // Create a valid COSBase object (using a concrete subclass)
        COSBase validObject = new COSInteger(42L, false); // Use long and boolean as required

        // Set the object at index 0
        cosArray.set(0, validObject);

        // Verify that the object at index 0 is the valid object set
        assertSame(validObject, cosArray.get(0), "The object at index 0 should be the valid object set.");
    }
}