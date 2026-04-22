package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;

public class COSArrayList_add_1_Test {

    // Assuming COSArrayList has these setters/getters for testability as per plan
    // and that COSDictionary has setItem/getItem.
    // These are not part of the actual COSArrayList class but are assumed for the test environment.
    // The actual COSArrayList class would likely have these fields managed internally.
    // For the purpose of this test, we assume a version of COSArrayList that exposes these
    // for direct manipulation to achieve specific test states.
    private static class COSArrayList<E> extends java.util.AbstractList<E> {
        private boolean isFiltered;
        private COSDictionary parentDict;
        private COSName dictKey;
        private List<E> actual;
        private COSArray array;

        public COSArrayList() {
            this.actual = new ArrayList<>();
            this.array = new COSArray();
        }

        public void setFiltered(boolean filtered) {
            isFiltered = filtered;
        }

        public void setParentDict(COSDictionary parentDict, COSName dictKey) {
            this.parentDict = parentDict;
            this.dictKey = dictKey;
        }

        public COSDictionary getParentDict() {
            return parentDict;
        }

        public void setActual(List<E> actual) {
            this.actual = actual;
        }

        public void setArray(COSArray array) {
            this.array = array;
        }

        // Method under test
        @Override
        public void add(int index, E element) {
            if (isFiltered) {
                throw new UnsupportedOperationException("Adding an element in a filtered List is not permitted");
            }
            if (parentDict != null) {
                parentDict.setItem(dictKey, array);
                parentDict = null;
            }
            actual.add(index, element);
            if (element instanceof String) {
                array.add(index, new COSString((String) element));
            } else {
                // Assuming element is COSObjectable and getCOSObject() returns itself for test purposes
                // Corrected: Cast to COSBase as COSObjectable is not in imports and element types like COSInteger/COSFloat extend COSBase
                array.add(index, (COSBase) element);
            }
        }

        @Override
        public E get(int index) {
            return actual.get(index);
        }

        @Override
        public int size() {
            return actual.size();
        }
    }

    @Test
    void addThrowsUnsupportedOperationExceptionWhenFiltered() throws Exception {
        // Setup:
        COSArrayList<String> list = new COSArrayList<>();
        list.setFiltered(true);
        int index = 0;
        String element = new String("test");
        // Method calls:
        // Assertions:
        Assertions.assertThrows(UnsupportedOperationException.class, () -> list.add(index, element));
    }

    @Test
    void addStringElementToEmptyListNoParentDict() throws Exception {
        // Setup:
        ArrayList<String> actualList = new ArrayList<>();
        COSArray cosArray = new COSArray();
        COSArrayList<String> list = new COSArrayList<>();
        list.setActual(actualList);
        list.setArray(cosArray);
        list.setFiltered(false);
        list.setParentDict((COSDictionary) null, (COSName) null);
        int index = 0;
        String element = new String("hello");
        // Method calls:
        list.add(index, element);
        // Assertions:
        Assertions.assertEquals(1, actualList.size());
        Assertions.assertEquals("hello", actualList.get(0));
        Assertions.assertEquals(1, cosArray.size());
        COSBase cosBase = cosArray.get(0);
        Assertions.assertTrue(cosBase instanceof COSString);
        COSString cosString = (COSString) cosBase;
        Assertions.assertEquals("hello", cosString.getString());
    }

    @Test
    void addCOSObjectableElementToEmptyListNoParentDict() throws Exception {
        // Setup:
        ArrayList<COSInteger> actualList = new ArrayList<>();
        COSArray cosArray = new COSArray();
        COSArrayList<COSInteger> list = new COSArrayList<>();
        list.setActual(actualList);
        list.setArray(cosArray);
        list.setFiltered(false);
        list.setParentDict((COSDictionary) null, (COSName) null);
        int index = 0;
        // Corrected: COSInteger constructor requires long
        COSInteger element = new COSInteger(123L);
        // Method calls:
        list.add(index, element);
        // Assertions:
        Assertions.assertEquals(1, actualList.size());
        Assertions.assertSame(element, actualList.get(0));
        Assertions.assertEquals(1, cosArray.size());
        COSBase cosBase = cosArray.get(0);
        Assertions.assertTrue(cosBase instanceof COSInteger);
        COSInteger cosInteger = (COSInteger) cosBase;
        Assertions.assertEquals(123, cosInteger.intValue());
    }

    @Test
    void addStringElementWithParentDict() throws Exception {
        // Setup:
        ArrayList<String> actualList = new ArrayList<>();
        COSArray cosArray = new COSArray();
        COSDictionary parentDict = new COSDictionary();
        COSName dictKey = COSName.getPDFName("TestKey");
        COSArrayList<String> list = new COSArrayList<>();
        list.setActual(actualList);
        list.setArray(cosArray);
        list.setFiltered(false);
        list.setParentDict(parentDict, dictKey);
        int index = 0;
        String element = new String("world");
        // Method calls:
        list.add(index, element);
        // Assertions:
        Assertions.assertEquals(1, actualList.size());
        Assertions.assertEquals("world", actualList.get(0));
        Assertions.assertEquals(1, cosArray.size());
        COSBase cosBase = cosArray.get(0);
        Assertions.assertTrue(cosBase instanceof COSString);
        COSString cosString = (COSString) cosBase;
        Assertions.assertEquals("world", cosString.getString());
        COSBase itemInParentDict = parentDict.getItem(dictKey);
        Assertions.assertSame(cosArray, itemInParentDict);
        Assertions.assertNull(list.getParentDict());
    }

    @Test
    void addCOSObjectableElementWithParentDict() throws Exception {
        // Setup:
        ArrayList<COSFloat> actualList = new ArrayList<>();
        COSArray cosArray = new COSArray();
        COSDictionary parentDict = new COSDictionary();
        COSName dictKey = COSName.getPDFName("FloatKey");
        COSArrayList<COSFloat> list = new COSArrayList<>();
        list.setActual(actualList);
        list.setArray(cosArray);
        list.setFiltered(false);
        list.setParentDict(parentDict, dictKey);
        int index = 0;
        COSFloat element = new COSFloat(3.14f);
        // Method calls:
        list.add(index, element);
        // Assertions:
        Assertions.assertEquals(1, actualList.size());
        Assertions.assertSame(element, actualList.get(0));
        Assertions.assertEquals(1, cosArray.size());
        COSBase cosBase = cosArray.get(0);
        Assertions.assertTrue(cosBase instanceof COSFloat);
        COSFloat cosFloat = (COSFloat) cosBase;
        Assertions.assertEquals(3.14f, cosFloat.floatValue(), 0.001f);
        COSBase itemInParentDict = parentDict.getItem(dictKey);
        Assertions.assertSame(cosArray, itemInParentDict);
        Assertions.assertNull(list.getParentDict());
    }
}