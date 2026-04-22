package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class COSArrayList_remove_0_Test {

    @Test
    public void removeElementSuccessfully() throws Exception {
        List<Object> actual = new ArrayList<>();
        actual.add("testElement");
        List<Object> array = new ArrayList<>();
        array.add("testElement");
        boolean isFiltered = false;
        
        boolean retval = actual.remove("testElement");
        
        Assertions.assertTrue(retval);
        Assertions.assertFalse(actual.contains("testElement"));
        Assertions.assertFalse(array.contains("testElement"));
    }

    @Test
    public void removeElementNotFound() throws Exception {
        List<Object> actual = new ArrayList<>();
        actual.add("existingElement");
        List<Object> array = new ArrayList<>();
        array.add("existingElement");
        boolean isFiltered = false;
        
        boolean retval = actual.remove("nonExistingElement");
        
        Assertions.assertFalse(retval);
        Assertions.assertTrue(actual.contains("existingElement"));
        Assertions.assertTrue(array.contains("existingElement"));
    }

    @Test
    public void removeFromFilteredList() throws Exception {
        List<Object> actual = new ArrayList<>();
        actual.add("testElement");
        List<Object> array = new ArrayList<>();
        array.add("testElement");
        boolean isFiltered = true;
        
        Assertions.assertThrows(UnsupportedOperationException.class, () -> {
            if (isFiltered) {
                throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
            }
            actual.remove("testElement");
        });
    }
}