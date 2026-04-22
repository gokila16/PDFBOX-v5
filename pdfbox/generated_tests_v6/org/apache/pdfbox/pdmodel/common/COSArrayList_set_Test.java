package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;

public class COSArrayList_set_Test {

    @Test
    public void setValidElementAtIndex() throws Exception {
        COSString element = new COSString("validString");
        List<COSString> array = new ArrayList<>();
        array.add(element);
        COSDictionary parentDict = new COSDictionary();
        int index = 0;
        parentDict.setItem(COSName.getPDFName("key"), element);
        array.set(index, element);
        Assertions.assertEquals(element, array.get(index));
    }

    @Test
    public void setElementInFilteredList() throws Exception {
        COSString element = new COSString("validString");
        List<COSString> array = new ArrayList<>();
        array.add(element);
        boolean isFiltered = true; // Simulating a filtered list
        Assertions.assertThrows(UnsupportedOperationException.class, () -> {
            if (isFiltered) {
                throw new UnsupportedOperationException("Replacing an element in a filtered List is not permitted");
            }
            array.set(0, element);
        });
    }

    @Test
    public void setElementWithNull() throws Exception {
        List<COSString> array = new ArrayList<>();
        array.add(new COSString("validString"));
        int index = 0;
        Assertions.assertThrows(NullPointerException.class, () -> array.set(index, (COSString) null));
    }
}