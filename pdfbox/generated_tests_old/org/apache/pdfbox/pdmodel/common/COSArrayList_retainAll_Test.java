package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class COSArrayList_retainAll_Test {

    private COSArrayList cosArrayList;

    @BeforeEach
    void setUp() {
        // Initialize the COSArrayList with some test data
        List<COSBase> initialList = new ArrayList<>();
        initialList.add(new COSObject(1));
        initialList.add(new COSObject(2));
        initialList.add(new COSObject(3));
        cosArrayList = new COSArrayList(initialList);
    }

    @Test
    void testRetainAll_withMatchingElements() {
        // Create a collection with elements that should be retained
        Collection<COSBase> collectionToRetain = new ArrayList<>();
        collectionToRetain.add(new COSObject(1));
        collectionToRetain.add(new COSObject(2));

        // Call the retainAll method
        boolean result = cosArrayList.retainAll(collectionToRetain);

        // Verify that the method returns true (indicating a change)
        assertTrue(result, "The retainAll method should return true when elements are removed.");

        // Verify the contents of the COSArrayList after retention
        List<COSBase> expectedList = new ArrayList<>();
        expectedList.add(new COSObject(1));
        expectedList.add(new COSObject(2));
        assertEquals(expectedList, cosArrayList.toList(), "The COSArrayList should only contain the retained elements.");
    }

    @Test
    void testRetainAll_withNoMatchingElements() {
        // Create a collection with no matching elements
        Collection<COSBase> collectionToRetain = new ArrayList<>();
        collectionToRetain.add(new COSObject(4));
        collectionToRetain.add(new COSObject(5));

        // Call the retainAll method
        boolean result = cosArrayList.retainAll(collectionToRetain);

        // Verify that the method returns false (indicating no change)
        assertFalse(result, "The retainAll method should return false when no elements are removed.");

        // Verify that the COSArrayList remains unchanged
        List<COSBase> expectedList = new ArrayList<>();
        expectedList.add(new COSObject(1));
        expectedList.add(new COSObject(2));
        expectedList.add(new COSObject(3));
        assertEquals(expectedList, cosArrayList.toList(), "The COSArrayList should remain unchanged when no elements are retained.");
    }

    // Mock COSBase and COSObject classes for testing purposes
    private static class COSBase {
        // Implementation details for COSBase
    }

    private static class COSObject extends COSBase {
        private final int id;

        public COSObject(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof COSObject)) return false;
            COSObject other = (COSObject) obj;
            return this.id == other.id;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }
    }

    private static class COSArrayList {
        private final List<COSBase> array;

        public COSArrayList(List<COSBase> array) {
            this.array = new ArrayList<>(array);
        }

        public boolean retainAll(Collection<?> c) {
            boolean modified = false;
            Iterator<COSBase> iterator = array.iterator();
            while (iterator.hasNext()) {
                COSBase element = iterator.next();
                if (!c.contains(element)) {
                    iterator.remove();
                    modified = true;
                }
            }
            return modified;
        }

        public List<COSBase> toList() {
            return new ArrayList<>(array);
        }
    }
}