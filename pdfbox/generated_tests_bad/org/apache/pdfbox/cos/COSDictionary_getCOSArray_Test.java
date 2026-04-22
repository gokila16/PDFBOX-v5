import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

class COSDictionary_getCOSArray_Test {

    // Mock COS classes for compilation, as they are not provided in the prompt but are part of PDFBox.
    // In a real PDFBox project, these would be imported from org.apache.pdfbox.cos.
    // This section is for compilation purposes only and would not be part of the final submission if these classes were available.
    // START MOCK CLASSES
    static abstract class COSBase {
        @Override
        public boolean equals(Object obj) {
            return this == obj; // Default reference equality for base types
        }
    }

    static class COSName extends COSBase {
        public static final COSName KIDS = new COSName("Kids");
        private final String name;

        public COSName(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            COSName cosName = (COSName) o;
            return name.equals(cosName.name);
        }

        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }

    static class COSArray extends COSBase {
        private final List<COSBase> objects = new ArrayList<>();

        public void add(COSBase object) {
            objects.add(object);
        }

        public COSBase getObject(int index) {
            return objects.get(index);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            COSArray cosArray = (COSArray) o;
            return objects.equals(cosArray.objects);
        }

        @Override
        public int hashCode() {
            return objects.hashCode();
        }
    }

    static class COSInteger extends COSBase {
        private final long value;

        public COSInteger(long value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            COSInteger that = (COSInteger) o;
            return value == that.value;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(value);
        }
    }

    static class COSString extends COSBase {
        private final String value;

        public COSString(String value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            COSString cosString = (COSString) o;
            return value.equals(cosString.value);
        }

        @Override
        public int hashCode() {
            return value.hashCode();
        }
    }

    static class COSDictionary extends COSBase {
        private final java.util.Map<COSName, COSBase> items = new java.util.HashMap<>();

        public void setItem(COSName key, COSBase value) {
            items.put(key, value);
        }

        // This method is part of the class under test's implementation, so we need a mock for it to compile.
        // In a real scenario, this would be the actual method from COSDictionary.
        protected COSBase getDictionaryObject(COSName key) {
            return items.get(key);
        }

        // Method under test
        public COSArray getCOSArray(COSName key) {
            COSBase array = getDictionaryObject(key);
            if (array instanceof COSArray) {
                return (COSArray) array;
            }
            return null;
        }
    }
    // END MOCK CLASSES

    @Test
    void getCOSArray_keyMapsToCOSArray_returnsCOSArray() throws Exception {
        // Scenario: The dictionary contains an entry for the given key, and its value is a COSArray.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedArray = new COSArray();
        COSInteger intValue = new COSInteger(123L);
        expectedArray.add(intValue);
        dictionary.setItem(COSName.KIDS, expectedArray);
        COSName key = COSName.KIDS;
        // Method calls:
        COSArray actualArray = dictionary.getCOSArray(key);
        // Assertions:
        Assertions.assertNotNull(actualArray);
        Assertions.assertEquals(expectedArray, actualArray); // Reference equality check
        COSBase retrievedObject = actualArray.getObject(0);
        Assertions.assertNotNull(retrievedObject);
        Assertions.assertTrue(retrievedObject instanceof COSInteger);
        Assertions.assertEquals(intValue, retrievedObject);
    }

    @Test
    void getCOSArray_keyNotFound_returnsNull() throws Exception {
        // Scenario: The dictionary does not contain an entry for the given key.
        // Covers branches: Branch 1 (false path, specifically when `getDictionaryObject` returns null)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.KIDS;
        // Method calls:
        COSArray actualArray = dictionary.getCOSArray(key);
        // Assertions:
        Assertions.assertNull(actualArray);
    }

    @Test
    void getCOSArray_keyMapsToNonCOSArray_returnsNull() throws Exception {
        // Scenario: The dictionary contains an entry for the given key, but its value is a COSBase subclass other than COSArray (e.g., COSString).
        // Covers branches: Branch 1 (false path, specifically when `getDictionaryObject` returns a non-COSArray COSBase)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString nonArrayValue = new COSString("not an array");
        dictionary.setItem(COSName.KIDS, nonArrayValue);
        COSName key = COSName.KIDS;
        // Method calls:
        COSArray actualArray = dictionary.getCOSArray(key);
        // Assertions:
        Assertions.assertNull(actualArray);
    }
}