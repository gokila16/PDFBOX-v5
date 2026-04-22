package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;

class COSArray_toCOSNameStringList_Test {

    @Test
    void testToCOSNameStringList_withValidCOSNames() {
        // Arrange: Create a COSArray with COSNames
        COSArray cosArray = new COSArray();
        COSName cosName1 = COSName.getPDFName("Name1");
        COSName cosName2 = COSName.getPDFName("Name2");
        COSName cosName3 = COSName.getPDFName("Name3");
        
        cosArray.add(cosName1);
        cosArray.add(cosName2);
        cosArray.add(cosName3);

        // Act: Call the method to test
        List<String> result = cosArray.toCOSNameStringList();

        // Assert: Verify the result is as expected
        List<String> expectedNames = Arrays.asList("Name1", "Name2", "Name3");
        assertEquals(expectedNames, result, "The list of COSNames should match the expected names.");
    }

    @Test
    void testToCOSNameStringList_withEmptyCOSArray() {
        // Arrange: Create an empty COSArray
        COSArray emptyCOSArray = new COSArray();

        // Act: Call the method to test
        List<String> result = emptyCOSArray.toCOSNameStringList();

        // Assert: Verify the result is an empty list
        assertEquals(Arrays.asList(), result, "The list should be empty for an empty COSArray.");
    }

    @Test
    void testToCOSNameStringList_withNonCOSNames() {
        // Arrange: Create a COSArray with non-COSName objects
        COSArray mixedCOSArray = new COSArray();
        mixedCOSArray.add(COSName.getPDFName("ValidName")); // Add a valid COSName
        mixedCOSArray.add(new COSString("String")); // Non-COSName object

        // Act & Assert: Verify that an exception is thrown when non-COSName objects are present
        assertThrows(ClassCastException.class, () -> {
            mixedCOSArray.toCOSNameStringList();
        }, "Expected a ClassCastException when the COSArray contains non-COSName objects.");
    }
}