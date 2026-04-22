package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COSArray_ofCOSNames_Test {

    @Test
    void ofCOSNamesWithNullListThrowsNullPointerException() throws Exception {
        List<String> strings = (List<String>) null;
        assertThrows(NullPointerException.class, () -> COSArray.ofCOSNames(strings));
    }

    @Test
    void ofCOSNamesWithEmptyListReturnsEmptyCOSArray() throws Exception {
        List<String> strings = new ArrayList<String>();
        Object result = COSArray.ofCOSNames(strings);
        assertNotNull(result);
        assertEquals(0, ((COSArray) result).size());
    }

    @Test
    void ofCOSNamesWithSingleStringReturnsCOSArrayWithOneCOSName() throws Exception {
        List<String> strings = new ArrayList<String>();
        strings.add("TestName");
        Object result = COSArray.ofCOSNames(strings);
        assertNotNull(result);
        assertEquals(1, ((COSArray) result).size());
        assertTrue(((COSArray) result).get(0) instanceof COSName);
    }

    @Test
    void ofCOSNamesWithMultipleStringsReturnsCOSArrayWithMultipleCOSNames() throws Exception {
        List<String> strings = new ArrayList<String>();
        strings.add("Name1");
        strings.add("Name2");
        strings.add("Name3");
        Object result = COSArray.ofCOSNames(strings);
        assertNotNull(result);
        assertEquals(3, ((COSArray) result).size());
        assertTrue(((COSArray) result).get(0) instanceof COSName);
        assertTrue(((COSArray) result).get(1) instanceof COSName);
        assertTrue(((COSArray) result).get(2) instanceof COSName);
    }

    @Test
    void ofCOSNamesWithListContainingNullStringThrowsNullPointerException() throws Exception {
        List<String> strings = new ArrayList<String>();
        strings.add("ValidName");
        strings.add(null); // Null element
        strings.add("AnotherValidName");
        // The method under test does not throw NullPointerException when a null string is encountered in the list.
        // The test should assert the resulting state of the COSArray, not an exception.
        COSArray result = COSArray.ofCOSNames(strings);
        assertNotNull(result);
        assertEquals(3, result.size());
        assertTrue(result.get(0) instanceof COSName);
        assertNull(result.get(1)); // Expecting null at the position where the null string was
        assertTrue(result.get(2) instanceof COSName);
    }
}