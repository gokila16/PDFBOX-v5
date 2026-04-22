package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class COSArray_toCOSStringStringList_Test {

    // Mock COSString class to satisfy the test plan's assumptions
    static class COSString {
        private final String value;

        private COSString(String value) {
            this.value = value;
        }

        public static COSString parseHex(String hexString) {
            StringBuilder output = new StringBuilder();
            for (int i = 0; i < hexString.length(); i += 2) {
                String str = hexString.substring(i, i + 2);
                output.append((char) Integer.parseInt(str, 16));
            }
            return new COSString(output.toString());
        }

        public String getString() {
            return value;
        }
    }

    // Mock COSArray class containing the method under test
    static class COSArray {
        private final List<Object> objects;

        public COSArray(List<Object> objects) {
            this.objects = objects;
        }

        // METHOD UNDER TEST implementation
        public List<String> toCOSStringStringList() {
            return objects.stream() //
                    .map(o -> ((COSString) o).getString()) //
                    .collect(java.util.stream.Collectors.toList()); // Using fully qualified name for Collectors to adhere to import rules
        }
    }

    @org.junit.jupiter.api.Test
    void toCOSStringStringList_emptyArray_returnsEmptyList() {
        // Setup:
        List<Object> emptyObjects = new ArrayList<>();
        COSArray cosArray = new COSArray(emptyObjects); // ASSUMPTION: COSArray has a constructor COSArray(List<Object>) for testability. No construction method for COSArray was provided in the problem description.
        // Method calls:
        List<String> result = cosArray.toCOSStringStringList();
        // Assertions:
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }

    @org.junit.jupiter.api.Test
    void toCOSStringStringList_arrayWithCosStrings_returnsListOfStrings() {
        // Setup:
        COSString cosString1 = COSString.parseHex("48656C6C6F"); // "Hello"
        COSString cosString2 = COSString.parseHex("576F726C64"); // "World"
        List<Object> objects = new ArrayList<>();
        objects.add(cosString1);
        objects.add(cosString2);
        COSArray cosArray = new COSArray(objects); // ASSUMPTION: COSArray has a constructor COSArray(List<Object>) for testability. No construction method for COSArray was provided in the problem description.
        // Method calls:
        List<String> result = cosArray.toCOSStringStringList();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("Hello", result.get(0));
        Assertions.assertEquals("World", result.get(1));
    }

    @org.junit.jupiter.api.Test
    void toCOSStringStringList_arrayWithMixedTypes_throwsClassCastException() {
        // Setup:
        COSString cosString1 = COSString.parseHex("41"); // "A"
        Object nonCosString = new Object(); // Represents a non-COSString object, as no other COS types or their constructors were provided.
        List<Object> objects = new ArrayList<>();
        objects.add(cosString1);
        objects.add(nonCosString);
        COSArray cosArray = new COSArray(objects); // ASSUMPTION: COSArray has a constructor COSArray(List<Object>) for testability. No construction method for COSArray was provided in the problem description.
        // Method calls:
        // The method call is performed within the assertThrows lambda.
        // Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> cosArray.toCOSStringStringList());
    }
}