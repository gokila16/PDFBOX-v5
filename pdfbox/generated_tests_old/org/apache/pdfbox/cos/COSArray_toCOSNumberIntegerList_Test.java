package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class COSArray_toCOSNumberIntegerList_Test {

    @Test
    void testToCOSNumberIntegerList_WithOnlyCOSNumbers() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSInteger(1L, false)); // Use long and boolean
        cosArray.add(new COSInteger(2L, false));
        cosArray.add(new COSInteger(3L, false));

        // Act
        List<Integer> result = cosArray.toCOSNumberIntegerList();

        // Assert
        assertEquals(List.of(1, 2, 3), result, "The list should contain the integer values of the COSNumbers.");
    }

    @Test
    void testToCOSNumberIntegerList_WithMixedTypes() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSInteger(10L, false)); // Use long and boolean
        cosArray.add(new COSString("Not a number")); // This should be ignored
        cosArray.add(new COSInteger(20L, false)); // Use long and boolean

        // Act
        List<Integer> result = cosArray.toCOSNumberIntegerList();

        // Assert
        assertEquals(List.of(10, 20), result, "The list should contain integers for COSNumbers and ignore non-COSNumbers.");
    }

    @Test
    void testToCOSNumberIntegerList_WithEmptyCOSArray() {
        // Arrange
        COSArray cosArray = new COSArray();

        // Act
        List<Integer> result = cosArray.toCOSNumberIntegerList();

        // Assert
        assertTrue(result.isEmpty(), "The list should be empty when the COSArray is empty.");
    }
}