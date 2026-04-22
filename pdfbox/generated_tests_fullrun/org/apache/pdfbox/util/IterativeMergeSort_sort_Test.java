package org.apache.pdfbox.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IterativeMergeSort_sort_Test {

    // Assuming IterativeMergeSort class exists with the specified sort method.
    // For compilation purposes, a dummy class might be needed if not provided externally.
    // Example dummy class (DO NOT INCLUDE IN FINAL OUTPUT):
    /*
    static class IterativeMergeSort {
        public static <T> void sort(List<T> list, Comparator<? super T> cmp) {
            if (list.size() < 2) {
                return;
            }

            // Simple bubble sort for demonstration, replace with actual merge sort logic
            // for real implementation. This is just to make the tests compile and pass
            // if the actual IterativeMergeSort is not available during compilation.
            for (int i = 0; i < list.size() - 1; i++) {
                for (int j = 0; j < list.size() - 1 - i; j++) {
                    if (cmp.compare(list.get(j), list.get(j + 1)) > 0) {
                        T temp = list.get(j);
                        list.set(j, list.get(j + 1));
                        list.set(j + 1, temp);
                    }
                }
            }
        }
    }
    */

    @Test
    void sortEmptyList() throws Exception {
        List<Integer> list = new ArrayList<>();
        // Comparator is not used for empty lists, but required by signature.
        Comparator<Integer> cmp = (a, b) -> a.compareTo(b);
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    void sortSingleElementList() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        // Comparator is not used for single-element lists, but required by signature.
        Comparator<Integer> cmp = (a, b) -> a.compareTo(b);
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(Arrays.asList(10), list);
    }

    @Test
    void sortTwoElementsReverseOrder() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(1);
        Comparator<Integer> cmp = (a, b) -> a.compareTo(b);
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(Arrays.asList(1, 2), list);
    }

    @Test
    void sortMultipleElementsUnsorted() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(8);
        list.add(1);
        list.add(9);
        Comparator<Integer> cmp = (a, b) -> a.compareTo(b);
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(Arrays.asList(1, 2, 5, 8, 9), list);
    }

    @Test
    void sortAlreadySortedList() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        Comparator<Integer> cmp = (a, b) -> a.compareTo(b);
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(Arrays.asList(1, 2, 3), list);
    }

    @Test
    void sortListWithDuplicates() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(4);
        list.add(1);
        list.add(5);
        list.add(9);
        list.add(2);
        list.add(6);
        Comparator<Integer> cmp = (a, b) -> a.compareTo(b);
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(Arrays.asList(1, 1, 2, 3, 4, 5, 6, 9), list);
    }

    @Test
    void sortListWithNegativeNumbers() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(-5);
        list.add(0);
        list.add(-2);
        list.add(3);
        Comparator<Integer> cmp = (a, b) -> a.compareTo(b);
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(Arrays.asList(-5, -2, 0, 3), list);
    }

    @Test
    void sortListWithCustomComparatorDescending() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(5);
        list.add(2);
        Comparator<Integer> cmp = (a, b) -> b.compareTo(a); // Descending order
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(Arrays.asList(5, 2, 1), list);
    }
}