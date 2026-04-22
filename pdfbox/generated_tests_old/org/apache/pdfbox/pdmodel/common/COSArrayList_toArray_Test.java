package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

class COSArrayList_toArray_Test {

    @Test
    void testToArrayWithEmptyArray() {
        // Arrange
        COSArrayList<String> cosArrayList = new COSArrayList<>();
        String[] expectedArray = new String[0];

        // Act
        String[] resultArray = cosArrayList.toArray(new String[0]);

        // Assert
        assertArrayEquals(expectedArray, resultArray, "The result array should be empty when the COSArrayList is empty.");
    }

    @Test
    void testToArrayWithNonEmptyArray() {
        // Arrange
        COSArrayList<String> cosArrayList = new COSArrayList<>();
        cosArrayList.add("Element1");
        cosArrayList.add("Element2");
        String[] expectedArray = {"Element1", "Element2"};

        // Act
        String[] resultArray = cosArrayList.toArray(new String[0]);

        // Assert
        assertArrayEquals(expectedArray, resultArray, "The result array should match the elements in the COSArrayList.");
    }

    @Test
    void testToArrayWithLargerArray() {
        // Arrange
        COSArrayList<String> cosArrayList = new COSArrayList<>();
        cosArrayList.add("Element1");
        cosArrayList.add("Element2");
        String[] largerArray = new String[5];

        // Act
        String[] resultArray = cosArrayList.toArray(largerArray);

        // Assert
        assertArrayEquals(new String[]{"Element1", "Element2", null, null, null}, resultArray, 
                          "The result array should contain the elements from the COSArrayList followed by nulls.");
    }

    @Test
    void testToArrayWithExactSizeArray() {
        // Arrange
        COSArrayList<String> cosArrayList = new COSArrayList<>();
        cosArrayList.add("Element1");
        cosArrayList.add("Element2");
        String[] exactSizeArray = new String[2];

        // Act
        String[] resultArray = cosArrayList.toArray(exactSizeArray);

        // Assert
        assertArrayEquals(new String[]{"Element1", "Element2"}, resultArray, 
                          "The result array should exactly match the elements in the COSArrayList when provided with an exact size array.");
    }
}