package org.apache.pdfbox.util;

import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

class IterativeMergeSort_sort_Test {

    @Test
    void happyPathSortTest() throws Exception {
        List<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 2));
        IterativeMergeSort.sort(list, Comparator.naturalOrder());
        Assertions.assertEquals(Arrays.asList(1, 2, 3), list);
    }

    @Test
    void edgeCaseSingleElementListTest() throws Exception {
        List<Integer> list = new ArrayList<>(Collections.singletonList(42));
        IterativeMergeSort.sort(list, Comparator.naturalOrder());
        Assertions.assertEquals(Collections.singletonList(42), list);
    }

    @Test
    void nullComparatorTest() throws Exception {
        List<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 2));
        Assertions.assertThrows(NullPointerException.class, () -> IterativeMergeSort.sort(list, null));
    }
}