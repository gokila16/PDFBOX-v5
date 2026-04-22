package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IterativeMergeSort_sort_Test {

    @Test
    public void testSort_WithUnsortedList_ShouldSortCorrectly() {
        // Arrange
        List<Integer> unsortedList = new ArrayList<>(Arrays.asList(5, 3, 8, 1, 2));
        Comparator<Integer> comparator = Integer::compareTo;

        // Act
        IterativeMergeSort.sort(unsortedList, comparator);

        // Assert
        List<Integer> expectedSortedList = Arrays.asList(1, 2, 3, 5, 8);
        assertEquals(expectedSortedList, unsortedList, "The list should be sorted in ascending order.");
    }

    @Test
    public void testSort_WithAlreadySortedList_ShouldRemainUnchanged() {
        // Arrange
        List<Integer> sortedList = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        Comparator<Integer> comparator = Integer::compareTo;

        // Act
        IterativeMergeSort.sort(sortedList, comparator);

        // Assert
        List<Integer> expectedSortedList = Arrays.asList(1, 2, 3, 4, 5);
        assertEquals(expectedSortedList, sortedList, "The list should remain unchanged as it is already sorted.");
    }

    @Test
    public void testSort_WithEmptyList_ShouldRemainEmpty() {
        // Arrange
        List<Integer> emptyList = new ArrayList<>();
        Comparator<Integer> comparator = Integer::compareTo;

        // Act
        IterativeMergeSort.sort(emptyList, comparator);

        // Assert
        assertEquals(0, emptyList.size(), "The empty list should remain empty after sorting.");
    }

    @Test
    public void testSort_WithSingleElementList_ShouldRemainUnchanged() {
        // Arrange
        List<Integer> singleElementList = new ArrayList<>(Arrays.asList(42));
        Comparator<Integer> comparator = Integer::compareTo;

        // Act
        IterativeMergeSort.sort(singleElementList, comparator);

        // Assert
        List<Integer> expectedList = Arrays.asList(42);
        assertEquals(expectedList, singleElementList, "The single element list should remain unchanged.");
    }
}