package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class COSArrayList_removeAll_Test {

    private COSArrayList cosArrayList;

    @BeforeEach
    void setUp() {
        // Initialize the COSArrayList with some test data
        cosArrayList = new COSArrayList();
        cosArrayList.add(new COSObject(1));
        cosArrayList.add(new COSObject(2));
        cosArrayList.add(new COSObject(3));
    }

    @Test
    void testRemoveAll_RemovesExistingElements() {
        // Prepare a collection of items to remove
        List<COSObject> itemsToRemove = new ArrayList<>();
        itemsToRemove.add(new COSObject(1));
        itemsToRemove.add(new COSObject(2));

        // Call the removeAll method
        boolean result = cosArrayList.removeAll(itemsToRemove);

        // Verify that the method returns true (indicating that elements were removed)
        assertTrue(result, "Expected removeAll to return true when items are removed.");

        // Verify the remaining elements in the COSArrayList
        List<COSBase> expectedRemaining = List.of(new COSObject(3));
        assertEquals(expectedRemaining, cosArrayList.getArray(), "Expected remaining elements to match after removal.");
    }

    @Test
    void testRemoveAll_NoElementsRemoved() {
        // Prepare a collection of items that are not in the COSArrayList
        List<COSObject> itemsToRemove = new ArrayList<>();
        itemsToRemove.add(new COSObject(4));
        itemsToRemove.add(new COSObject(5));

        // Call the removeAll method
        boolean result = cosArrayList.removeAll(itemsToRemove);

        // Verify that the method returns false (indicating that no elements were removed)
        assertTrue(!result, "Expected removeAll to return false when no items are removed.");

        // Verify that the COSArrayList remains unchanged
        List<COSBase> expectedRemaining = List.of(new COSObject(1), new COSObject(2), new COSObject(3));
        assertEquals(expectedRemaining, cosArrayList.getArray(), "Expected elements to remain unchanged.");
    }
}

// Mock classes for the test
class COSArrayList {
    private final List<COSBase> array = new ArrayList<>();

    public void add(COSBase item) {
        array.add(item);
    }

    public List<COSBase> getArray() {
        return new ArrayList<>(array);
    }

    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object item : c) {
            if (item instanceof COSObject) {
                COSBase itemCOSBase = ((COSObject) item).getCOSObject();
                for (int i = array.size() - 1; i >= 0; i--) {
                    if (itemCOSBase.equals(array.get(i))) {
                        array.remove(i);
                        modified = true;
                    }
                }
            }
        }
        return modified;
    }
}

class COSObject extends COSBase {
    private final int value;

    public COSObject(int value) {
        this.value = value;
    }

    public COSBase getCOSObject() {
        return this;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof COSObject)) return false;
        COSObject other = (COSObject) obj;
        return this.value == other.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}

class COSBase {
    // Base class for COS objects
}