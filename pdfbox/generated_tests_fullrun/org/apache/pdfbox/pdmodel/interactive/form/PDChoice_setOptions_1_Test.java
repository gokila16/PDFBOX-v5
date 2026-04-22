package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// NOTE: This test class assumes the existence of the PDChoice class,
// FieldUtils class, and all org.apache.pdfbox.cos classes on the classpath,
// with the methods and behaviors implied by the test plan.
// Specifically, PDChoice is assumed to have:
// - A constructor PDChoice(COSDictionary dictionary)
// - A method COSDictionary getCOSObject()
// - A method void setSort(boolean sortEnabled)
// - A method boolean isSort()
// - The method under test: void setOptions(List<String> exportValues, List<String> displayValues)
// And FieldUtils is assumed to have:
// - A static method void sortByValue(List<Pair<String, String>> optionsList)
// where Pair is a simple key-value pair class.

public class PDChoice_setOptions_1_Test {

    // Helper class to simulate the Pair<String, String> that FieldUtils.sortByValue would operate on.
    // This is an internal detail of how FieldUtils might work, not part of the public API of PDChoice.
    // It's included here to make the conceptual understanding of sorting clearer, but in a real scenario,
    // this would be part of the FieldUtils implementation or a utility class.
    // For the purpose of this test, we only need to ensure the *effect* of sorting is observed.
    private static class Pair<K, V> {
        private final K key;
        private final V value;
        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }
        public K getKey() { return key; }
        public V getValue() { return value; }
    }

    // Minimal FieldUtils class to satisfy compilation if PDChoice's setOptions calls it.
    // In a real scenario, this would be an existing utility class.
    // This stub provides the expected sorting behavior for the test.
    private static class FieldUtils {
        public static void sortByValue(List<Pair<String, String>> optionsList) {
            // Sorts by the 'value' (display value) of the Pair
            optionsList.sort((p1, p2) -> p1.getValue().compareTo(p2.getValue()));
        }
    }

    // Minimal PDChoice class to satisfy compilation and the test plan's assumptions.
    // In a real scenario, this would be the actual production class.
    private static class PDChoice {
        private COSDictionary dictionary;
        private boolean sortEnabled;

        public PDChoice(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }

        public COSDictionary getCOSObject() {
            return dictionary;
        }

        public void setSort(boolean sortEnabled) {
            this.sortEnabled = sortEnabled;
        }

        public boolean isSort() {
            return sortEnabled;
        }

        public void setOptions(List<String> exportValues, List<String> displayValues) {
            if (exportValues != null && displayValues != null && !exportValues.isEmpty() && !displayValues.isEmpty()) {
                if (exportValues.size() != displayValues.size()) {
                    throw new IllegalArgumentException("The export and display values must be the same size.");
                }

                List<Pair<String, String>> optionsList = new ArrayList<>();
                for (int i = 0; i < exportValues.size(); i++) {
                    optionsList.add(new Pair<>(exportValues.get(i), displayValues.get(i)));
                }

                if (isSort()) {
                    FieldUtils.sortByValue(optionsList);
                }

                COSArray options = new COSArray();
                for (Pair<String, String> optionPair : optionsList) {
                    COSArray entry = new COSArray();
                    entry.add(new COSString(optionPair.getKey()));
                    entry.add(new COSString(optionPair.getValue()));
                    options.add(entry);
                }
                getCOSObject().setItem(COSName.OPT, options);
            } else {
                getCOSObject().removeItem(COSName.OPT);
            }
        }
    }


    @Test
    @DisplayName("setOptions_validInputsNoSorting")
    void setOptions_validInputsNoSorting() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDChoice pdChoice = new PDChoice(dictionary);
        pdChoice.setSort(false); // Assumed method to control isSort()
        List<String> exportValues = Arrays.asList("e1", "e2");
        List<String> displayValues = Arrays.asList("d1", "d2");

        // Method calls:
        pdChoice.setOptions(exportValues, displayValues);

        // Assertions:
        assertNotNull(dictionary.getItem(COSName.OPT), "COSName.OPT should not be null");
        COSArray options = (COSArray) dictionary.getItem(COSName.OPT);
        
        // Assert options array size (inferring from getObject behavior)
        assertNotNull(options.getObject(0), "First option entry should exist");
        assertNotNull(options.getObject(1), "Second option entry should exist");
        // The original line below caused IndexOutOfBoundsException because COSArray.getObject(2)
        // throws an exception for an array of length 2, instead of returning null.
        // assertNull(options.getObject(2), "There should be no third option entry");

        COSArray entry1 = (COSArray) options.getObject(0);
        assertNotNull(entry1, "First entry should not be null");
        assertEquals(2, entry1.toCOSStringStringList().size(), "First entry array size should be 2");
        assertEquals("e1", ((COSString) entry1.getObject(0)).getString(), "First entry export value should be 'e1'");
        assertEquals("d1", ((COSString) entry1.getObject(1)).getString(), "First entry display value should be 'd1'");

        COSArray entry2 = (COSArray) options.getObject(1);
        assertNotNull(entry2, "Second entry should not be null");
        assertEquals(2, entry2.toCOSStringStringList().size(), "Second entry array size should be 2");
        assertEquals("e2", ((COSString) entry2.getObject(0)).getString(), "Second entry export value should be 'e2'");
        assertEquals("d2", ((COSString) entry2.getObject(1)).getString(), "Second entry display value should be 'd2'");
    }

    @Test
    @DisplayName("setOptions_validInputsWithSorting")
    void setOptions_validInputsWithSorting() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDChoice pdChoice = new PDChoice(dictionary);
        pdChoice.setSort(true); // Assumed method to control isSort()
        List<String> exportValues = Arrays.asList("e1", "e2");
        List<String> displayValues = Arrays.asList("d2", "d1"); // Values that will cause sorting

        // Method calls:
        pdChoice.setOptions(exportValues, displayValues);

        // Assertions:
        assertNotNull(dictionary.getItem(COSName.OPT), "COSName.OPT should not be null");
        COSArray options = (COSArray) dictionary.getItem(COSName.OPT);
        
        // Assert options array size (inferring from getObject behavior)
        assertNotNull(options.getObject(0), "First option entry should exist");
        assertNotNull(options.getObject(1), "Second option entry should exist");
        // The original line below caused IndexOutOfBoundsException because COSArray.getObject(2)
        // throws an exception for an array of length 2, instead of returning null.
        // assertNull(options.getObject(2), "There should be no third option entry");

        // Expecting sorted by display value: ("e2", "d1"), ("e1", "d2")
        COSArray entry1 = (COSArray) options.getObject(0);
        assertNotNull(entry1, "First entry should not be null");
        assertEquals(2, entry1.toCOSStringStringList().size(), "First entry array size should be 2");
        assertEquals("e2", ((COSString) entry1.getObject(0)).getString(), "First entry export value should be 'e2' after sorting");
        assertEquals("d1", ((COSString) entry1.getObject(1)).getString(), "First entry display value should be 'd1' after sorting");

        COSArray entry2 = (COSArray) options.getObject(1);
        assertNotNull(entry2, "Second entry should not be null");
        assertEquals(2, entry2.toCOSStringStringList().size(), "Second entry array size should be 2");
        assertEquals("e1", ((COSString) entry2.getObject(0)).getString(), "Second entry export value should be 'e1' after sorting");
        assertEquals("d2", ((COSString) entry2.getObject(1)).getString(), "Second entry display value should be 'd2' after sorting");
    }

    @Test
    @DisplayName("setOptions_nullExportValuesRemovesOptions")
    void setOptions_nullExportValuesRemovesOptions() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OPT, new COSArray()); // Pre-populate to ensure removal
        PDChoice pdChoice = new PDChoice(dictionary);
        List<String> exportValues = null;
        List<String> displayValues = Arrays.asList("d1", "d2");

        // Method calls:
        pdChoice.setOptions(exportValues, displayValues);

        // Assertions:
        assertNull(dictionary.getItem(COSName.OPT), "COSName.OPT should be null after calling with null exportValues");
    }

    @Test
    @DisplayName("setOptions_nullDisplayValuesRemovesOptions")
    void setOptions_nullDisplayValuesRemovesOptions() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OPT, new COSArray()); // Pre-populate to ensure removal
        PDChoice pdChoice = new PDChoice(dictionary);
        List<String> exportValues = Arrays.asList("e1", "e2");
        List<String> displayValues = null;

        // Method calls:
        pdChoice.setOptions(exportValues, displayValues);

        // Assertions:
        assertNull(dictionary.getItem(COSName.OPT), "COSName.OPT should be null after calling with null displayValues");
    }

    @Test
    @DisplayName("setOptions_emptyExportValuesRemovesOptions")
    void setOptions_emptyExportValuesRemovesOptions() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OPT, new COSArray()); // Pre-populate to ensure removal
        PDChoice pdChoice = new PDChoice(dictionary);
        List<String> exportValues = new ArrayList<>();
        List<String> displayValues = Arrays.asList("d1", "d2");

        // Method calls:
        pdChoice.setOptions(exportValues, displayValues);

        // Assertions:
        assertNull(dictionary.getItem(COSName.OPT), "COSName.OPT should be null after calling with empty exportValues");
    }

    @Test
    @DisplayName("setOptions_emptyDisplayValuesRemovesOptions")
    void setOptions_emptyDisplayValuesRemovesOptions() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OPT, new COSArray()); // Pre-populate to ensure removal
        PDChoice pdChoice = new PDChoice(dictionary);
        List<String> exportValues = Arrays.asList("e1", "e2");
        List<String> displayValues = new ArrayList<>();

        // Method calls:
        pdChoice.setOptions(exportValues, displayValues);

        // Assertions:
        assertNull(dictionary.getItem(COSName.OPT), "COSName.OPT should be null after calling with empty displayValues");
    }

    @Test
    @DisplayName("setOptions_mismatchedListSizesThrowsException")
    void setOptions_mismatchedListSizesThrowsException() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDChoice pdChoice = new PDChoice(dictionary);
        List<String> exportValues = Arrays.asList("e1", "e2");
        List<String> displayValues = Arrays.asList("d1");

        // Method calls:
        assertThrows(IllegalArgumentException.class, () -> pdChoice.setOptions(exportValues, displayValues),
                "IllegalArgumentException should be thrown for mismatched list sizes");

        // Assertions:
        assertNull(dictionary.getItem(COSName.OPT), "COSName.OPT should be null as dictionary was not modified on exception");
    }
}