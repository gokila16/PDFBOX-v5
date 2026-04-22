package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_addAll_1_Test {

    private COSArray targetArray;
    private COSArray sourceArray;

    @BeforeEach
    void setUp() {
        targetArray = new COSArray();
        sourceArray = new COSArray();
        
        // Adding some initial objects to the source array
        sourceArray.add(new COSInteger(1L, false)); // Use long and boolean
        sourceArray.add(new COSInteger(2L, false)); // Use long and boolean
    }

    @Test
    void testAddAll_WithNonNullObjectList_ShouldAddObjectsAndUpdateState() {
        // Act
        targetArray.addAll(sourceArray);

        // Assert that the target array now contains the objects from the source array
        assertEquals(2, targetArray.size(), "Target array should contain 2 objects after adding.");

        // Since containsAll is not available, we can check individual elements
        assertTrue(targetArray.get(0).equals(sourceArray.get(0)), "Target array should contain the first object from the source array.");
        assertTrue(targetArray.get(1).equals(sourceArray.get(1)), "Target array should contain the second object from the source array.");
    }

    @Test
    void testAddAll_WithNullObjectList_ShouldNotModifyTargetArray() {
        // Act
        targetArray.addAll(null);

        // Assert that the target array remains empty
        assertEquals(0, targetArray.size(), "Target array should remain empty when adding null.");
    }
}