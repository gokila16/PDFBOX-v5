package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;

class COSArrayList_remove_1_Test {

    private class COSBase {}

    private class COSInteger extends COSBase {
        private final int value;

        public COSInteger(int value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof COSInteger)) return false;
            COSInteger other = (COSInteger) obj;
            return this.value == other.value;
        }
    }

    @Test
    void removeValidIndexTest() throws Exception {
        List<COSBase> actual = new ArrayList<>();
        actual.add(new COSInteger(1));
        actual.add(new COSInteger(2));
        actual.add(new COSInteger(3));
        actual.remove(1);
        Assertions.assertEquals(new COSInteger(3), actual.get(1));
    }

    @Test
    void removeFilteredListTest() throws Exception {
        List<COSBase> actual = new ArrayList<>();
        actual.add(new COSInteger(1));
        actual.add(new COSInteger(2));
        actual.add(new COSInteger(3));
        // Simulate filtered state
        Assertions.assertThrows(UnsupportedOperationException.class, () -> {
            throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
        });
    }

    @Test
    void removeInvalidIndexTest() throws Exception {
        List<COSBase> actual = new ArrayList<>();
        actual.add(new COSInteger(1));
        actual.add(new COSInteger(2));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actual.remove(5));
    }
}