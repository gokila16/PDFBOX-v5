package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.function.Executable;

public class PDRectlinearMeasureDictionary_getAreas_Test {

    // Helper class to allow setting items on the internal dictionary for testing purposes.
    // In a real scenario, PDRectlinearMeasureDictionary would likely extend PDDictionaryWrapper
    // which provides setItem and getCOSObject. For this test, we simulate that behavior.
    public static class PDRectlinearMeasureDictionary extends org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary {
        private final COSDictionary dictionary;

        public PDRectlinearMeasureDictionary() {
            COSDictionary cosDict = new COSDictionary(); // Create the dictionary first
            super(cosDict); // Pass it to the super constructor to ensure proper initialization
            this.dictionary = cosDict; // Store it for our own getCOSObject() override
        }

        // Override getCOSObject to return our controlled dictionary
        @Override
        public COSDictionary getCOSObject() {
            return dictionary;
        }

        // Provide a public setItem method for testing, as implied by the test plan.
        // This method would typically be protected in the actual PDFBox class hierarchy
        // (e.g., from PDDictionaryWrapper).
        public void setItem(COSName key, org.apache.pdfbox.cos.COSBase value) {
            dictionary.setItem(key, value);
        }
    }

    @Test
    void getAreasReturnsNullWhenCOSArrayIsNull() throws Exception {
        // Scenario: Verifies that getAreas() returns null when the underlying COSDictionary does not contain an entry for COSName.A,
        // or if getCOSArray(COSName.A) explicitly returns null.
        // Covers branches: Branch 1 (a is null), Branch 2 (false)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assuming the default constructor creates an internal COSDictionary that, by default,
        // returns null for getCOSArray(COSName.A) if COSName.A is not set.
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getAreas();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getAreasReturnsEmptyArrayWhenCOSArrayIsEmpty() throws Exception {
        // Scenario: Verifies that getAreas() returns an empty PDNumberFormatDictionary array when the underlying COSDictionary
        // contains an empty COSArray for COSName.A.
        // Covers branches: Branch 1 (a is not null), Branch 2 (true), Branch 3 (false)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray emptyArray = new COSArray();
        // Assuming PDRectlinearMeasureDictionary extends COSDictionary or has a public setItem method
        // to allow setting the internal COSDictionary's content.
        instance.setItem(COSName.A, emptyArray);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getAreas();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    void getAreasReturnsPopulatedArrayWhenCOSArrayHasDictionaries() throws Exception {
        // Scenario: Verifies that getAreas() returns a populated PDNumberFormatDictionary array when the underlying COSDictionary
        // contains a COSArray with COSDictionary elements for COSName.A.
        // Covers branches: Branch 1 (a is not null), Branch 2 (true), Branch 3 (true), Branch 4 (successful cast)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        COSArray populatedArray = new COSArray();
        populatedArray.add(dict1);
        populatedArray.add(dict2);
        // Assuming PDRectlinearMeasureDictionary extends COSDictionary or has a public setItem method
        instance.setItem(COSName.A, populatedArray);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getAreas();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertNotNull(result[0]);
        Assertions.assertNotNull(result[1]);
        Assertions.assertTrue(result[0] instanceof PDNumberFormatDictionary);
        Assertions.assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }

    @Test
    void getAreasThrowsClassCastExceptionWhenCOSArrayHasNonDictionaryElements() throws Exception {
        // Scenario: Verifies that getAreas() throws a ClassCastException when the underlying COSDictionary
        // contains a COSArray with elements that are not COSDictionary objects.
        // Covers branches: Branch 1 (a is not null), Branch 2 (true), Branch 3 (true), Branch 4 (ClassCastException)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSName nonDictElement = COSName.A; // Using COSName as a non-COSDictionary COSBase
        COSArray mixedArray = new COSArray();
        mixedArray.add(nonDictElement);
        // Assuming PDRectlinearMeasureDictionary extends COSDictionary or has a public setItem method
        instance.setItem(COSName.A, mixedArray);
        // Method calls:
        Executable executable = () -> instance.getAreas();
        // Assertions:
        Assertions.assertThrows(ClassCastException.class, executable);
    }
}