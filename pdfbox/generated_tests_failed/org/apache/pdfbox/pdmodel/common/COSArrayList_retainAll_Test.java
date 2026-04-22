package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;

public class COSArrayList_retainAll_Test
{
    // The COSArrayList class is not provided, but its behavior is implied by the tests.
    // For the purpose of this test class, we assume COSArrayList exists and behaves as expected
    // based on the test plan's assertions.

    @Test
    public void retainAllWithEmptyCollection() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSInteger int1 = COSInteger.get(1L);
        COSInteger int2 = COSInteger.get(2L);
        cosArray.add(int1);
        cosArray.add(int2);
        actualList.add(int1);
        actualList.add(int2);
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<COSBase> emptyCollection = new ArrayList<>();

        // Method calls:
        boolean result = list.retainAll(emptyCollection);
        int cosArraySize = cosArray.size();
        int actualListSize = actualList.size();

        // Assertions:
        Assertions.assertTrue(result);
        Assertions.assertEquals(0, actualListSize);
        Assertions.assertEquals(2, cosArraySize); // Expect array to be unchanged by the first loop
        Assertions.assertEquals(int1, cosArray.getObject(0));
        Assertions.assertEquals(int2, cosArray.getObject(1));
    }

    @Test
    public void retainAllWithEmptyCollectionAndEmptyCOSArrayList() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<COSBase> emptyCollection = new ArrayList<>();

        // Method calls:
        boolean result = list.retainAll(emptyCollection);
        int cosArraySize = cosArray.size();
        int actualListSize = actualList.size();

        // Assertions:
        Assertions.assertFalse(result);
        Assertions.assertEquals(0, actualListSize);
        Assertions.assertEquals(0, cosArraySize);
    }

    @Test
    public void retainAllWithNonEmptyCollectionAndEmptyCOSArrayList() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<COSBase> collectionWithElements = new ArrayList<>();
        collectionWithElements.add(COSInteger.get(1L));

        // Method calls:
        boolean result = list.retainAll(collectionWithElements);
        int cosArraySize = cosArray.size();
        int actualListSize = actualList.size();

        // Assertions:
        Assertions.assertFalse(result);
        Assertions.assertEquals(0, actualListSize);
        Assertions.assertEquals(0, cosArraySize);
    }

    @Test
    public void retainAllWithAllElementsPresent() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSInteger int1 = COSInteger.get(1L);
        COSInteger int2 = COSInteger.get(2L);
        cosArray.add(int1);
        cosArray.add(int2);
        actualList.add(int1);
        actualList.add(int2);
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<COSBase> collectionWithAllElements = new ArrayList<>();
        collectionWithAllElements.add(int1);
        collectionWithAllElements.add(int2);

        // Method calls:
        boolean result = list.retainAll(collectionWithAllElements);
        int cosArraySize = cosArray.size();
        int actualListSize = actualList.size();
        COSBase cosArrayObject0 = cosArray.getObject(0);
        COSBase cosArrayObject1 = cosArray.getObject(1);

        // Assertions:
        Assertions.assertFalse(result);
        Assertions.assertEquals(2, actualListSize);
        Assertions.assertEquals(2, cosArraySize);
        Assertions.assertEquals(int1, actualList.get(0));
        Assertions.assertEquals(int2, actualList.get(1));
        Assertions.assertEquals(int1, cosArrayObject0);
        Assertions.assertEquals(int2, cosArrayObject1);
    }

    @Test
    public void retainAllWithSomeElementsRetained() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSInteger int1 = COSInteger.get(1L);
        COSInteger int2 = COSInteger.get(2L);
        COSInteger int3 = COSInteger.get(3L);
        cosArray.add(int1);
        cosArray.add(int2);
        cosArray.add(int3);
        actualList.add(int1);
        actualList.add(int2);
        actualList.add(int3);
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<COSBase> collectionToRetain = new ArrayList<>();
        collectionToRetain.add(int1);
        collectionToRetain.add(int3);

        // Method calls:
        boolean result = list.retainAll(collectionToRetain);
        int cosArraySize = cosArray.size();
        int actualListSize = actualList.size();

        // Assertions:
        Assertions.assertTrue(result);
        Assertions.assertEquals(2, actualListSize);
        Assertions.assertEquals(int1, actualList.get(0));
        Assertions.assertEquals(int3, actualList.get(1));
        Assertions.assertEquals(0, cosArraySize); // Due to the specific inner loop logic, array becomes empty
    }

    @Test
    public void retainAllWithNoCommonElements() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSInteger int1 = COSInteger.get(1L);
        COSInteger int2 = COSInteger.get(2L);
        cosArray.add(int1);
        cosArray.add(int2);
        actualList.add(int1);
        actualList.add(int2);
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<COSBase> collectionWithNoCommonElements = new ArrayList<>();
        collectionWithNoCommonElements.add(COSInteger.get(3L));
        collectionWithNoCommonElements.add(COSInteger.get(4L));

        // Method calls:
        boolean result = list.retainAll(collectionWithNoCommonElements);
        int cosArraySize = cosArray.size();
        int actualListSize = actualList.size();

        // Assertions:
        Assertions.assertTrue(result);
        Assertions.assertEquals(0, actualListSize);
        Assertions.assertEquals(0, cosArraySize);
    }

    @Test
    public void retainAllWithNonCOSObjectableElementInCollection() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSInteger int1 = COSInteger.get(1L);
        cosArray.add(int1);
        actualList.add(int1);
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<Object> collectionWithNonCOSObjectable = new ArrayList<>();
        collectionWithNonCOSObjectable.add(int1); // A valid COSObjectable
        collectionWithNonCOSObjectable.add("not a COSObjectable"); // An invalid element

        // Method calls:
        Assertions.assertThrows(ClassCastException.class, () -> list.retainAll(collectionWithNonCOSObjectable));
        // No further assertions needed as the exception is the expected outcome.
    }

    @Test
    public void retainAllWithNullCollection() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        List<COSBase> actualList = new ArrayList<>();
        COSInteger int1 = COSInteger.get(1L);
        cosArray.add(int1);
        actualList.add(int1);
        COSArrayList list = new COSArrayList(actualList, cosArray);
        Collection<COSBase> nullCollection = null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> list.retainAll(nullCollection));
        // No further assertions needed as the exception is the expected outcome.
    }
}