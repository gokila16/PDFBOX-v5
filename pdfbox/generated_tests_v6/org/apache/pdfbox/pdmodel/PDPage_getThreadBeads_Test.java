package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_getThreadBeads_Test {

    @Test
    public void happyPathTestGetThreadBeads() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary validBead1 = new COSDictionary();
        COSDictionary validBead2 = new COSDictionary();
        cosArray.add(validBead1);
        cosArray.add(validBead2);
        
        PDPage page = new PDPage() {
            @Override
            public COSArray getCOSArray(COSName name) {
                return cosArray;
            }
        };

        List<PDThreadBead> actualList = page.getThreadBeads();
        int expectedListSize = 2;

        Assertions.assertEquals(expectedListSize, actualList.size(), "The size of the returned list should match the expected size.");
        Assertions.assertNotNull(actualList.get(0), "The first element in the list should not be null.");
    }

    @Test
    public void emptyListTestGetThreadBeads() throws Exception {
        COSArray cosArray = new COSArray();

        PDPage page = new PDPage() {
            @Override
            public COSArray getCOSArray(COSName name) {
                return cosArray;
            }
        };

        List<PDThreadBead> actualList = page.getThreadBeads();

        Assertions.assertTrue(actualList.isEmpty(), "The returned list should be empty when there are no thread beads.");
    }

    @Test
    public void nullBeadHandlingTestGetThreadBeads() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary validBead = new COSDictionary();
        cosArray.add(validBead);
        cosArray.add((COSBase) null);

        PDPage page = new PDPage() {
            @Override
            public COSArray getCOSArray(COSName name) {
                return cosArray;
            }
        };

        List<PDThreadBead> actualList = page.getThreadBeads();
        int expectedListSize = 2;
        int indexOfNull = 1;

        Assertions.assertEquals(expectedListSize, actualList.size(), "The size of the returned list should match the expected size, including null entries.");
        Assertions.assertNull(actualList.get(indexOfNull), "The entry at the specified index should be null.");
    }
}