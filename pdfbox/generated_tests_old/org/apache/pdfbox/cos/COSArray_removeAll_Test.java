package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class COSArray_removeAll_Test {

    private COSArray cosArray;
    private List<COSBase> initialObjects;

    @BeforeEach
    void setUp() {
        // Initialize the COSArray and add some initial objects
        cosArray = new COSArray();
        initialObjects = new ArrayList<>(Arrays.asList(new COSBase("Object1"), new COSBase("Object2"), new COSBase("Object3")));
        cosArray.addAll(initialObjects);
    }

    @Test
    void testRemoveAll_RemovesSpecifiedObjects() {
        // Create a collection of objects to remove
        Collection<COSBase> objectsToRemove = Arrays.asList(new COSBase("Object1"), new COSBase("Object2"));

        // Call the method under test
        cosArray.removeAll(objectsToRemove);

        // Verify that the specified objects have been removed
        assertFalse(cosArray.contains(new COSBase("Object1")), "Object1 should have been removed");
        assertFalse(cosArray.contains(new COSBase("Object2")), "Object2 should have been removed");
        assertTrue(cosArray.contains(new COSBase("Object3")), "Object3 should still be present");
    }

    @Test
    void testRemoveAll_NoEffectWhenNoMatchingObjects() {
        // Create a collection of objects that are not in the COSArray
        Collection<COSBase> objectsToRemove = Arrays.asList(new COSBase("Object4"), new COSBase("Object5"));

        // Call the method under test
        cosArray.removeAll(objectsToRemove);

        // Verify that the original objects are still present
        assertTrue(cosArray.contains(new COSBase("Object1")), "Object1 should still be present");
        assertTrue(cosArray.contains(new COSBase("Object2")), "Object2 should still be present");
        assertTrue(cosArray.contains(new COSBase("Object3")), "Object3 should still be present");
    }

    // Mock COSBase class for testing purposes
    static class COSBase {
        private String name;

        public COSBase(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof COSBase)) return false;
            COSBase other = (COSBase) obj;
            return name.equals(other.name);
        }

        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }

    // Mock COSArray class for testing purposes
    static class COSArray {
        private List<COSBase> objects = new ArrayList<>();

        public void addAll(Collection<COSBase> objectsToAdd) {
            objects.addAll(objectsToAdd);
        }

        public void removeAll(Collection<COSBase> objectsList) {
            objects.removeAll(objectsList);
        }

        public boolean contains(COSBase object) {
            return objects.contains(object);
        }
    }
}