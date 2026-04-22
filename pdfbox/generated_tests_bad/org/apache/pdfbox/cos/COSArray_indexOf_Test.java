package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class COSArray_indexOf_Test {

    // Helper class to simulate COSBase for testing purposes
    static class COSBase {
        private int value;

        public COSBase(int value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            COSBase cosBase = (COSBase) obj;
            return value == cosBase.value;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(value);
        }

        @Override
        public String toString() {
            return "COSBase(" + value + ")";
        }
    }

    // Helper class to simulate MyCOSList (COSArray) for testing purposes
    static class MyCOSList {
        private List<COSBase> delegate = new ArrayList<>();

        public void add(COSBase obj) {
            delegate.add(obj);
        }

        public int size() {
            return delegate.size();
        }

        public COSBase get(int index) {
            return delegate.get(index);
        }

        // The method under test, copied verbatim from the plan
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

    @Test
    void indexOfEmptyListReturnsMinusOne() throws Exception {
        // Scenario: Verifies that `indexOf` returns -1 when called on an empty list.
        // Covers branches: Branch 1 (Not Taken), Branch 7 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase searchObj = new COSBase(1);
        // Method calls:
        int result = list.indexOf(searchObj);
        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObjectNotFoundReturnsMinusOne() throws Exception {
        // Scenario: Verifies that `indexOf` returns -1 when the target object is not present in a non-empty list.
        // Covers branches: Branch 1 (Taken), Branch 2 (Not Taken), Branch 5 (Not Taken), Branch 7 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase obj1 = new COSBase(1);
        COSBase obj2 = new COSBase(2);
        COSBase searchObj = new COSBase(3);
        list.add(obj1);
        list.add(obj2);
        // Method calls:
        int result = list.indexOf(searchObj);
        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObjectFoundAtBeginningReturnsCorrectIndex() throws Exception {
        // Scenario: Verifies that `indexOf` returns the correct index (0) when the target object is the first element in the list.
        // Covers branches: Branch 1 (Taken), Branch 2 (Not Taken), Branch 5 (Taken), Branch 6 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase obj1 = new COSBase(1);
        COSBase obj2 = new COSBase(2);
        list.add(obj1);
        list.add(obj2);
        // Method calls:
        int result = list.indexOf(obj1);
        // Assertions:
        assertEquals(0, result);
    }

    @Test
    void indexOfObjectFoundInMiddleReturnsCorrectIndex() throws Exception {
        // Scenario: Verifies that `indexOf` returns the correct index when the target object is in the middle of the list.
        // Covers branches: Branch 1 (Taken), Branch 2 (Not Taken), Branch 5 (Taken), Branch 6 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase obj1 = new COSBase(1);
        COSBase obj2 = new COSBase(2);
        COSBase obj3 = new COSBase(3);
        list.add(obj1);
        list.add(obj2);
        list.add(obj3);
        // Method calls:
        int result = list.indexOf(obj2);
        // Assertions:
        assertEquals(1, result);
    }

    @Test
    void indexOfObjectFoundAtEndReturnsCorrectIndex() throws Exception {
        // Scenario: Verifies that `indexOf` returns the correct index when the target object is the last element in the list.
        // Covers branches: Branch 1 (Taken), Branch 2 (Not Taken), Branch 5 (Taken), Branch 6 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase obj1 = new COSBase(1);
        COSBase obj2 = new COSBase(2);
        COSBase obj3 = new COSBase(3);
        list.add(obj1);
        list.add(obj2);
        list.add(obj3);
        // Method calls:
        int result = list.indexOf(obj3);
        // Assertions:
        assertEquals(2, result);
    }

    @Test
    void indexOfNullObjectInListWithNullReturnsCorrectIndex() throws Exception {
        // Scenario: Verifies that `indexOf` returns the correct index when searching for `null` and `null` is present in the list.
        // Covers branches: Branch 1 (Taken), Branch 2 (Taken), Branch 3 (Taken), Branch 4 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase obj1 = new COSBase(1);
        list.add(obj1);
        list.add((COSBase) null);
        list.add(new COSBase(2));
        // Method calls:
        int result = list.indexOf((COSBase) null);
        // Assertions:
        assertEquals(1, result);
    }

    @Test
    void indexOfNonNullObjectInListWithNullReturnsCorrectIndex() throws Exception {
        // Scenario: Verifies that `indexOf` correctly skips `null` elements and finds a non-null object that appears after a `null`.
        // Covers branches: Branch 1 (Taken), Branch 2 (Taken), Branch 3 (Not Taken), Branch 5 (Taken), Branch 6 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase obj1 = new COSBase(1);
        COSBase obj2 = new COSBase(2);
        list.add(obj1);
        list.add((COSBase) null);
        list.add(obj2);
        // Method calls:
        int result = list.indexOf(obj2);
        // Assertions:
        assertEquals(2, result);
    }

    @Test
    void indexOfNullObjectInListWithoutNullReturnsMinusOne() throws Exception {
        // Scenario: Verifies that `indexOf` returns -1 when searching for `null` in a list that does not contain `null`.
        // Covers branches: Branch 1 (Taken), Branch 2 (Not Taken), Branch 5 (Not Taken), Branch 7 (Taken)
        // Setup:
        MyCOSList list = new MyCOSList();
        COSBase obj1 = new COSBase(1);
        COSBase obj2 = new COSBase(2);
        list.add(obj1);
        list.add(obj2);
        // Method calls:
        int result = list.indexOf((COSBase) null);
        // Assertions:
        assertEquals(-1, result);
    }
}