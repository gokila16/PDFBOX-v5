import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_toCOSNumberIntegerList_Test {

    // --- Mock/Stub classes required for the test plan without Mockito ---

    // Abstract base class for COS objects
    static abstract class COSBase {
        // No methods needed for this test plan, just for type hierarchy
    }

    // COSNumber implementation
    static class COSNumber extends COSBase {
        private final int value;

        private COSNumber(int value) {
            this.value = value;
        }

        public static COSNumber get(String value) {
            return new COSNumber(Integer.parseInt(value));
        }

        public int intValue() {
            return value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            COSNumber cosNumber = (COSNumber) o;
            return value == cosNumber.value;
        }

        @Override
        public int hashCode() {
            return value;
        }
    }

    // Non-COSNumber types for testing Branch 2 (not-taken path)
    static class COSString extends COSBase {
        // No specific methods needed for this test, just its type
    }

    static class COSDictionary extends COSBase {
        // No specific methods needed for this test, just its type
    }

    // COSArray implementation with the method under test
    static class COSArray extends COSBase {
        private final List<COSBase> objects;

        public COSArray() {
            this.objects = new ArrayList<>();
        }

        public COSArray(List<COSBase> objects) {
            this.objects = new ArrayList<>(objects);
        }

        public int size() {
            return objects.size();
        }

        public COSBase getObject(int i) {
            if (i < 0 || i >= objects.size()) {
                throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + objects.size());
            }
            return objects.get(i);
        }

        // Method under test, copied verbatim from the plan
        public List<Integer> toCOSNumberIntegerList() {
            List<Integer> numbers = new ArrayList<>(size());
            for (int i = 0; i < size(); i++) {
                COSBase num = getObject(i);
                if (num instanceof COSNumber) {
                    numbers.add(((COSNumber) num).intValue());
                } else {
                    numbers.add(null);
                }
            }
            return numbers;
        }
    }

    // --- Test Methods ---

    @Test
    void shouldReturnEmptyListForEmptyArray() throws Exception {
        // Setup: An instance of the class under test, cosArrayInstance, is prepared.
        // It is configured such that cosArrayInstance.size() returns 0.
        COSArray cosArrayInstance = new COSArray(Collections.emptyList());

        // Method calls:
        List<Integer> result = cosArrayInstance.toCOSNumberIntegerList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(Collections.emptyList(), result);
    }

    @Test
    void shouldReturnListOfIntegersForArrayOfNumbers() throws Exception {
        // Setup: An instance of the class under test, cosArrayInstance, is prepared.
        // It is configured such that cosArrayInstance.size() returns 3.
        // cosArrayInstance.getObject(0) is configured to return COSNumber.get("10").
        // cosArrayInstance.getObject(1) is configured to return COSNumber.get("20").
        // cosArrayInstance.getObject(2) is configured to return COSNumber.get("30").
        List<COSBase> setupObjects = new ArrayList<>();
        setupObjects.add(COSNumber.get("10"));
        setupObjects.add(COSNumber.get("20"));
        setupObjects.add(COSNumber.get("30"));
        COSArray cosArrayInstance = new COSArray(setupObjects);

        // Method calls:
        List<Integer> result = cosArrayInstance.toCOSNumberIntegerList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        Assertions.assertEquals(10, result.get(0));
        Assertions.assertEquals(20, result.get(1));
        Assertions.assertEquals(30, result.get(2));
    }

    @Test
    void shouldReturnListOfNullsForArrayOfNonNumbers() throws Exception {
        // Setup: An instance of the class under test, cosArrayInstance, is prepared.
        // It is configured such that cosArrayInstance.size() returns 2.
        // cosArrayInstance.getObject(0) is configured to return a COSBase object that is not an instance of COSNumber (e.g., a COSString or COSDictionary).
        // cosArrayInstance.getObject(1) is configured to return another COSBase object that is not an instance of COSNumber.
        List<COSBase> setupObjects = new ArrayList<>();
        setupObjects.add(new COSString()); // Not a COSNumber
        setupObjects.add(new COSDictionary()); // Not a COSNumber
        COSArray cosArrayInstance = new COSArray(setupObjects);

        // Method calls:
        List<Integer> result = cosArrayInstance.toCOSNumberIntegerList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertNull(result.get(0));
        Assertions.assertNull(result.get(1));
    }

    @Test
    void shouldReturnMixedListOfIntegersAndNullsForMixedArray() throws Exception {
        // Setup: An instance of the class under test, cosArrayInstance, is prepared.
        // It is configured such that cosArrayInstance.size() returns 4.
        // cosArrayInstance.getObject(0) is configured to return COSNumber.get("5").
        // cosArrayInstance.getObject(1) is configured to return a COSBase object that is not an instance of COSNumber.
        // cosArrayInstance.getObject(2) is configured to return COSNumber.get("15").
        // cosArrayInstance.getObject(3) is configured to return a COSBase object that is not an instance of COSNumber.
        List<COSBase> setupObjects = new ArrayList<>();
        setupObjects.add(COSNumber.get("5"));
        setupObjects.add(new COSString()); // Not a COSNumber
        setupObjects.add(COSNumber.get("15"));
        setupObjects.add(new COSDictionary()); // Not a COSNumber
        COSArray cosArrayInstance = new COSArray(setupObjects);

        // Method calls:
        List<Integer> result = cosArrayInstance.toCOSNumberIntegerList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(4, result.size());
        Assertions.assertEquals(5, result.get(0));
        Assertions.assertNull(result.get(1));
        Assertions.assertEquals(15, result.get(2));
        Assertions.assertNull(result.get(3));
    }
}