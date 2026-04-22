package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class IterativeMergeSort_sort_Test {

    // Assuming IterativeMergeSort is in the same package or accessible.
    // For the purpose of this test, we assume its existence and static sort method.

    @Test
    void sortEmptyList() throws Exception {
        List<Integer> list = new ArrayList<>();
        Comparator<Integer> cmp = Comparator.naturalOrder();
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    void sortSingleElementList() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        Comparator<Integer> cmp = Comparator.naturalOrder();
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(1, list.size());
        Assertions.assertEquals(10, list.get(0));
    }

    @Test
    void sortAlreadySortedList() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        List<Integer> expectedList = new ArrayList<>();
        expectedList.add(1);
        expectedList.add(2);
        expectedList.add(3);
        Comparator<Integer> cmp = Comparator.naturalOrder();
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(expectedList, list);
    }

    @Test
    void sortReverseOrderList() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(2);
        list.add(1);
        List<Integer> expectedList = new ArrayList<>();
        expectedList.add(1);
        expectedList.add(2);
        expectedList.add(3);
        Comparator<Integer> cmp = Comparator.naturalOrder();
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(expectedList, list);
    }

    @Test
    void sortUnsortedListWithDuplicates() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(8);
        list.add(2);
        list.add(5);
        List<Integer> expectedList = new ArrayList<>();
        expectedList.add(2);
        expectedList.add(2);
        expectedList.add(5);
        expectedList.add(5);
        expectedList.add(8);
        Comparator<Integer> cmp = Comparator.naturalOrder();
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(expectedList, list);
    }

    @Test
    void sortListWithCustomComparatorDescending() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(2);
        List<Integer> expectedList = new ArrayList<>();
        expectedList.add(3);
        expectedList.add(2);
        expectedList.add(1);
        Comparator<Integer> cmp = Comparator.reverseOrder();
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(expectedList, list);
    }

    @Test
    void sortListWithNullElementsAndNaturalOrder() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(null);
        list.add(2);
        Comparator<Integer> cmp = Comparator.naturalOrder();
        Assertions.assertThrows(NullPointerException.class, () -> IterativeMergeSort.sort(list, cmp));
    }

    @Test
    void sortListWithNullElementsAndNullsLastComparator() throws Exception {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(null);
        list.add(2);
        list.add(null);
        list.add(3);
        List<Integer> expectedList = new ArrayList<>();
        expectedList.add(1);
        expectedList.add(2);
        expectedList.add(3);
        expectedList.add(null);
        expectedList.add(null);
        Comparator<Integer> cmp = Comparator.nullsLast(Comparator.naturalOrder());
        IterativeMergeSort.sort(list, cmp);
        Assertions.assertEquals(expectedList, list);
    }
}