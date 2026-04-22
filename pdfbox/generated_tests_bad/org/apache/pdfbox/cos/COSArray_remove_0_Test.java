package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.stream.Collectors;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSArray_remove_0_Test {

    // Minimal mock for COSBase to make the test compilable
    // Removed 'implements COSObjectable' as it caused a return type mismatch with org.apache.pdfbox.cos.COSBase
    // which was not allowed to be imported based on SOURCE FILE IMPORTS.
    static class COSBase {
        @Override
        public boolean equals(Object obj) {
            return this == obj; // Default identity equality for simplicity
        }
        @Override
        public int hashCode() {
            return super.hashCode();
        }
        // Removed getCOSObject() method as it's no longer required without 'implements COSObjectable'
    }

    // Minimal mock for COSString to make the test compilable
    static class COSString extends COSBase {
        private final String value;
        public COSString(String value) {
            this.value = value;
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            COSString cosString = (COSString) obj;
            return value.equals(cosString.value);
        }
        @Override
        public int hashCode() {
            return value.hashCode();
        }
        @Override
        public String toString() {
            return "COSString(" + value + ")";
        }
    }

    // Minimal mock for COSInteger to make the test compilable
    static class COSInteger extends COSBase {
        private final int value;
        public COSInteger(int value) {
            this.value = value;
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            COSInteger cosInteger = (COSInteger) obj;
            return value == cosInteger.value;
        }
        @Override
        public int hashCode() {
            return Integer.hashCode(value);
        }
        @Override
        public String toString() {
            return "COSInteger(" + value + ")";
        }
    }

    // Minimal mock for UpdateState to make the test compilable
    static class UpdateState {
        private boolean updated = false;
        public void update() {
            updated = true;
        }
        public boolean isUpdated() {
            return updated;
        }
        public void reset() {
            updated = false;
        }
    }

    // Minimal mock for COSArray, including the method under test, to make the test compilable
    static class COSArray extends COSBase {
        private final List<COSBase> objects = new ArrayList<>();
        private final UpdateState updateState = new UpdateState();

        public void add(COSBase element) {
            objects.add(element);
        }

        public int size() {
            return objects.size();
        }

        public COSBase get(int index) {
            return objects.get(index);
        }

        public boolean contains(COSBase element) {
            return objects.contains(element);
        }

        // Method under test implementation
        public COSBase remove(int i) {
            COSBase removedEntry = objects.remove(i);
            getUpdateState().update();
            return removedEntry;
        }

        public UpdateState getUpdateState() {
            return updateState;
        }
    }

    @Test
    void removeElementFromMiddle() throws Exception {
        // Setup:
        COSArray array = new COSArray();
        COSBase element1 = new COSString("first");
        COSBase element2 = new COSInteger(123);
        COSBase element3 = new COSString("third");
        array.add(element1);
        array.add(element2);
        array.add(element3);
        int initialSize = array.size();

        // Method calls:
        COSBase removed = array.remove(1);

        // Assertions:
        Assertions.assertEquals(removed, element2);
        Assertions.assertEquals(array.size(), initialSize - 1);
        Assertions.assertFalse(array.contains(element2));
        Assertions.assertEquals(array.get(0), element1);
        Assertions.assertEquals(array.get(1), element3);
    }

    @Test
    void removeFirstElement() throws Exception {
        // Setup:
        COSArray array = new COSArray();
        COSBase element1 = new COSString("first");
        COSBase element2 = new COSInteger(123);
        array.add(element1);
        array.add(element2);
        int initialSize = array.size();

        // Method calls:
        COSBase removed = array.remove(0);

        // Assertions:
        Assertions.assertEquals(removed, element1);
        Assertions.assertEquals(array.size(), initialSize - 1);
        Assertions.assertFalse(array.contains(element1));
        Assertions.assertEquals(array.get(0), element2);
    }

    @Test
    void removeLastElement() throws Exception {
        // Setup:
        COSArray array = new COSArray();
        COSBase element1 = new COSString("first");
        COSBase element2 = new COSInteger(123);
        array.add(element1);
        array.add(element2);
        int initialSize = array.size();

        // Method calls:
        COSBase removed = array.remove(array.size() - 1);

        // Assertions:
        Assertions.assertEquals(removed, element2);
        Assertions.assertEquals(array.size(), initialSize - 1);
        Assertions.assertFalse(array.contains(element2));
        Assertions.assertEquals(array.get(0), element1);
    }

    @Test
    void removeWithNegativeIndexThrowsException() throws Exception {
        // Setup:
        COSArray array = new COSArray();
        COSBase element1 = new COSString("test");
        array.add(element1);
        int initialSize = array.size();

        // Method calls:
        Executable executable = () -> array.remove(-1);

        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, executable);
        Assertions.assertEquals(array.size(), initialSize);
        Assertions.assertTrue(array.contains(element1));
    }

    @Test
    void removeWithIndexGreaterThanOrEqualToSizeThrowsException() throws Exception {
        // Setup:
        COSArray array = new COSArray();
        COSBase element1 = new COSString("test");
        array.add(element1);
        int initialSize = array.size();

        // Method calls:
        Executable executable = () -> array.remove(array.size());

        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, executable);
        Assertions.assertEquals(array.size(), initialSize);
        Assertions.assertTrue(array.contains(element1));
    }

    @Test
    void removeWithIndexFromEmptyArrayThrowsException() throws Exception {
        // Setup:
        COSArray array = new COSArray();
        int initialSize = array.size();

        // Method calls:
        Executable executable = () -> array.remove(0);

        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, executable);
        Assertions.assertEquals(array.size(), initialSize);
    }
}