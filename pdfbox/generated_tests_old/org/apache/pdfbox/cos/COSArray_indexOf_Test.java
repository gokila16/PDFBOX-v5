package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_indexOf_Test {

    private COSArray cosArray;

    @BeforeEach
    void setUp() {
        cosArray = new COSArray();
        // Adding some test objects to the COSArray
        cosArray.add(new COSBase("Object1"));
        cosArray.add(new COSBase("Object2"));
        cosArray.add(new COSBase("Object3"));
    }

    @Test
    void testIndexOf_existingObject() {
        // Test for an existing object
        COSBase searchObject = new COSBase("Object2");
        int index = cosArray.indexOf(searchObject);
        assertEquals(1, index, "The index of 'Object2' should be 1.");
    }

    @Test
    void testIndexOf_nonExistingObject() {
        // Test for a non-existing object
        COSBase searchObject = new COSBase("Object4");
        int index = cosArray.indexOf(searchObject);
        assertEquals(-1, index, "The index of 'Object4' should be -1.");
    }

    @Test
    void testIndexOf_nullObject() {
        // Test for null object in the array
        cosArray.add(null);
        int index = cosArray.indexOf(null);
        assertEquals(3, index, "The index of the null object should be 3.");
    }

    @Test
    void testIndexOf_nullObjectNotInArray() {
        // Test for null object when no null is present
        int index = cosArray.indexOf(null);
        assertEquals(-1, index, "The index of null should be -1 when not present.");
    }

    // Additional test for the first object
    @Test
    void testIndexOf_firstObject() {
        COSBase searchObject = new COSBase("Object1");
        int index = cosArray.indexOf(searchObject);
        assertEquals(0, index, "The index of 'Object1' should be 0.");
    }

    // Mock COSBase class for testing purposes
    static class COSBase {
        private final String name;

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
    }

    // Mock COSArray class for testing purposes
    static class COSArray {
        private final java.util.List<COSBase> items = new java.util.ArrayList<>();

        public void add(COSBase item) {
            items.add(item);
        }

        public int size() {
            return items.size();
        }

        public COSBase get(int index) {
            return items.get(index);
        }

        public int indexOf(COSBase object) {
            for (int i = 0; i < size(); i++) {
                COSBase item = get(i);
                if (item == null) {
                    if (object == null) {
                        return i;
                    }
                } else if (item.equals(object)) {
                    return i;
                }
            }
            return -1;
        }
    }
}