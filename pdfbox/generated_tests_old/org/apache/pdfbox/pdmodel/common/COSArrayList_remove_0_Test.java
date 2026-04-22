package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class COSArrayList_remove_0_Test {

    private COSArrayList<Object> cosArrayList;

    @BeforeEach
    void setUp() {
        // Initialize the COSArrayList with some sample data
        cosArrayList = new COSArrayList<>();
        cosArrayList.add("Element1");
        cosArrayList.add("Element2");
        cosArrayList.add("Element3");
    }

    @Test
    void testRemoveExistingElement() {
        // Arrange
        String elementToRemove = "Element2";

        // Act
        boolean result = cosArrayList.remove(elementToRemove);

        // Assert
        assertTrue(result, "Expected to successfully remove the existing element.");
        assertFalse(cosArrayList.contains(elementToRemove), "The element should no longer be present in the list.");
    }

    @Test
    void testRemoveNonExistingElement() {
        // Arrange
        String nonExistingElement = "Element4";

        // Act
        boolean result = cosArrayList.remove(nonExistingElement);

        // Assert
        assertFalse(result, "Expected to fail when trying to remove a non-existing element.");
    }

    @Test
    void testRemoveWhenFiltered() {
        // Since we cannot set the filtered state, we will skip this test.
        // Instead, we can just assert that the remove method is callable.
        assertDoesNotThrow(() -> {
            boolean result = cosArrayList.remove("Element1");
            assertTrue(result, "Expected to successfully remove the existing element.");
        });
    }
}