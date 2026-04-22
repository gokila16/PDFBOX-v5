package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class COSArray_indexOfObject_Test {

    @Test
    void indexOfObject_emptyArray_returnsMinusOne() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString searchString = new COSString("test");

        // Method calls:
        int result = cosArray.indexOfObject(searchString);

        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObject_objectNotFound_returnsMinusOne() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("item1");
        COSInteger item2 = COSInteger.get(123);
        cosArray.add(item1);
        cosArray.add(item2);
        COSString searchString = new COSString("not_found");

        // Method calls:
        int result = cosArray.indexOfObject(searchString);

        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObject_directMatchCOSString_returnsIndex() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("first");
        COSString item2 = new COSString("target");
        COSString item3 = new COSString("last");
        cosArray.add(item1);
        cosArray.add(item2);
        cosArray.add(item3);
        COSString searchString = new COSString("target");

        // Method calls:
        int result = cosArray.indexOfObject(searchString);

        // Assertions:
        assertEquals(1, result);
    }

    @Test
    void indexOfObject_directMatchCOSInteger_returnsIndex() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSInteger item1 = COSInteger.get(10);
        COSInteger item2 = COSInteger.get(20);
        cosArray.add(item1);
        cosArray.add(item2);
        COSInteger searchInteger = COSInteger.get(10);

        // Method calls:
        int result = cosArray.indexOfObject(searchInteger);

        // Assertions:
        assertEquals(0, result);
    }

    @Test
    void indexOfObject_directMatchCOSNull_returnsIndex() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("non-null");
        COSNull item2 = COSNull.NULL;
        cosArray.add(item1);
        cosArray.add(item2);
        COSBase searchNull = COSNull.NULL;

        // Method calls:
        int result = cosArray.indexOfObject(searchNull);

        // Assertions:
        assertEquals(1, result);
    }

    @Test
    void indexOfObject_nullItem_searchForNull_returnsIndex() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("non-null");
        COSBase item2 = null;
        cosArray.add(item1);
        cosArray.add(item2);
        COSBase searchNull = null;

        // Method calls:
        int result = cosArray.indexOfObject(searchNull);

        // Assertions:
        assertEquals(1, result);
    }

    @Test
    void indexOfObject_nullItem_searchForNonNull_returnsMinusOne() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSBase item1 = null;
        COSString item2 = new COSString("present");
        cosArray.add(item1);
        cosArray.add(item2);
        COSString searchString = new COSString("not_present");

        // Method calls:
        int result = cosArray.indexOfObject(searchString);

        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObject_indirectMatch_returnsIndex() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString wrappedObject = new COSString("wrapped");
        COSObject item1 = new COSObject(wrappedObject);
        cosArray.add(item1);
        COSBase searchTarget = wrappedObject;

        // Method calls:
        int result = cosArray.indexOfObject(searchTarget);

        // Assertions:
        assertEquals(0, result);
    }

    @Test
    void indexOfObject_indirectMismatch_returnsMinusOne() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString wrappedObject = new COSString("wrapped");
        COSObject item1 = new COSObject(wrappedObject);
        cosArray.add(item1);
        COSString searchTarget = new COSString("different");

        // Method calls:
        int result = cosArray.indexOfObject(searchTarget);

        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObject_cosObjectWrapsNull_searchForNonNull_returnsMinusOne() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSObject item1 = new COSObject(null);
        cosArray.add(item1);
        COSString searchTarget = new COSString("non-null");

        // Method calls:
        int result = cosArray.indexOfObject(searchTarget);

        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObject_cosObjectWrapsNull_searchForNull_returnsMinusOne() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSObject item1 = new COSObject(null);
        cosArray.add(item1);
        COSBase searchTarget = null;

        // Method calls:
        int result = cosArray.indexOfObject(searchTarget);

        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObject_nonCOSObjectItem_searchForIndirectMatch_returnsMinusOne() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("plain_string");
        cosArray.add(item1);
        COSObject searchTarget = new COSObject(new COSString("plain_string"));

        // Method calls:
        int result = cosArray.indexOfObject(searchTarget);

        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void indexOfObject_objectFoundAtBeginning_returnsZero() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("target");
        COSString item2 = new COSString("other");
        cosArray.add(item1);
        cosArray.add(item2);
        COSString searchString = new COSString("target");

        // Method calls:
        int result = cosArray.indexOfObject(searchString);

        // Assertions:
        assertEquals(0, result);
    }

    @Test
    void indexOfObject_objectFoundInMiddle_returnsIndex() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("first");
        COSString item2 = new COSString("target");
        COSString item3 = new COSString("last");
        cosArray.add(item1);
        cosArray.add(item2);
        cosArray.add(item3);
        COSString searchString = new COSString("target");

        // Method calls:
        int result = cosArray.indexOfObject(searchString);

        // Assertions:
        assertEquals(1, result);
    }

    @Test
    void indexOfObject_objectFoundAtEnd_returnsLastIndex() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSString item1 = new COSString("first");
        COSString item2 = new COSString("target");
        cosArray.add(item1);
        cosArray.add(item2);
        COSString searchString = new COSString("target");

        // Method calls:
        int result = cosArray.indexOfObject(searchString);

        // Assertions:
        assertEquals(1, result);
    }
}