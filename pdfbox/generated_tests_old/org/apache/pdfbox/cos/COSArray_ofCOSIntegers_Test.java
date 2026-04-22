package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class COSArray_ofCOSIntegers_Test {

    @Test
    public void testOfCOSIntegers_withPositiveIntegers() {
        // Arrange
        List<Integer> inputIntegers = Arrays.asList(1, 2, 3, 4, 5);

        // Act
        COSArray resultArray = COSArray.ofCOSIntegers(inputIntegers);

        // Assert
        assertEquals(5, resultArray.size(), "The size of the COSArray should match the input list size.");
        for (int i = 0; i < inputIntegers.size(); i++) {
            assertEquals(COSInteger.get(inputIntegers.get(i).longValue()), resultArray.get(i), 
                         "The COSInteger at index " + i + " should match the input integer.");
        }
    }

    @Test
    public void testOfCOSIntegers_withEmptyList() {
        // Arrange
        List<Integer> inputIntegers = Arrays.asList();

        // Act
        COSArray resultArray = COSArray.ofCOSIntegers(inputIntegers);

        // Assert
        assertEquals(0, resultArray.size(), "The COSArray should be empty for an empty input list.");
    }

    @Test
    public void testOfCOSIntegers_withNegativeIntegers() {
        // Arrange
        List<Integer> inputIntegers = Arrays.asList(-1, -2, -3);

        // Act
        COSArray resultArray = COSArray.ofCOSIntegers(inputIntegers);

        // Assert
        assertEquals(3, resultArray.size(), "The size of the COSArray should match the input list size.");
        for (int i = 0; i < inputIntegers.size(); i++) {
            assertEquals(COSInteger.get(inputIntegers.get(i).longValue()), resultArray.get(i), 
                         "The COSInteger at index " + i + " should match the input integer.");
        }
    }
}