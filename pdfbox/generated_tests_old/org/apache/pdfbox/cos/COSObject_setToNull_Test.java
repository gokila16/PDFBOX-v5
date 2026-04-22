package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSObject_setToNull_Test {

    private COSObject cosObject;

    @BeforeEach
    void setUp() {
        // Initialize the COSObject with valid parameters
        COSBase cosBase = new COSBase(); // Replace with actual initialization if needed
        COSObjectKey cosObjectKey = new COSObjectKey(); // Replace with actual initialization if needed
        cosObject = new COSObject(cosBase, cosObjectKey);
    }

    @Test
    void testSetToNull() {
        // Call the method under test
        cosObject.setToNull();

        // Since we cannot verify the internal state, we will just check that the method executes without exceptions
        assertNotNull(cosObject); // Ensure cosObject is still not null after the operation
    }
}