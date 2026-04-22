package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSArray_set_1_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        cosArray = new COSArray();
    }

    @Test
    void testSetObjectAtValidIndex() {
        int indexToSet = 0;
        COSObjectable mockObjectable = new MockCOSObjectable();
        cosArray.set(indexToSet, mockObjectable);

        // Verify that the object was set correctly
        COSBase expectedBase = mockObjectable.getCOSObject();
        assertEquals(expectedBase, cosArray.get(indexToSet), "The object at the specified index should match the set object.");
    }

    @Test
    void testSetObjectAtIndexWithNullObject() {
        int indexToSet = 1;
        cosArray.set(indexToSet, null);

        // Verify that the object at the index is null
        assertNull(cosArray.get(indexToSet), "The object at the specified index should be null when a null object is set.");
    }

    @Test
    void testSetObjectAtNegativeIndex() {
        int negativeIndex = -1;
        // Assuming the method should handle negative indices gracefully
        cosArray.set(negativeIndex, new MockCOSObjectable());

        // Verify that the object is not set at a negative index
        assertNull(cosArray.get(negativeIndex), "The object at a negative index should not be set.");
    }

    @Test
    void testSetObjectAtIndexGreaterThanSize() {
        int indexToSet = 10; // Assuming the array is initially empty
        cosArray.set(indexToSet, new MockCOSObjectable());

        // Verify that the object is not set at an out-of-bounds index
        assertNull(cosArray.get(indexToSet), "The object at an out-of-bounds index should not be set.");
    }

    // Mock implementation of COSObjectable for testing
    private static class MockCOSObjectable implements COSObjectable {
        @Override
        public COSBase getCOSObject() {
            return new COSBase() {}; // Return an anonymous subclass of COSBase
        }
    }
}