package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class FDFTemplate_getFields_Test {

    @Test
    public void getFieldsReturnsNullWhenNoFieldsArray() throws Exception {
        // Setup:
        FDFTemplate instance = new FDFTemplate();
        // By default, a new COSDictionary (or FDFTemplate acting as one) will return null for getCOSArray(COSName.FIELDS) if no item is set.

        // Method calls:
        List<FDFField> result = instance.getFields();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getFieldsReturnsEmptyListWhenFieldsArrayIsEmpty() throws Exception {
        // Setup:
        FDFTemplate instance = new FDFTemplate();
        COSArray emptyArray = new COSArray();
        // Assuming FDFTemplate extends COSDictionary, allowing setItem to manipulate its internal state.
        instance.setItem(COSName.FIELDS, emptyArray);

        // Method calls:
        List<FDFField> result = instance.getFields();

        // Assertions:
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
        assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getFieldsReturnsListOfFDFFieldsWhenFieldsArrayHasEntries() throws Exception {
        // Setup:
        FDFTemplate instance = new FDFTemplate();
        COSDictionary fieldDict1 = new COSDictionary();
        COSDictionary fieldDict2 = new COSDictionary();
        COSArray populatedArray = new COSArray();
        populatedArray.add(fieldDict1);
        populatedArray.add(fieldDict2);
        // Assuming FDFTemplate extends COSDictionary, allowing setItem to manipulate its internal state.
        instance.setItem(COSName.FIELDS, populatedArray);

        // Method calls:
        List<FDFField> result = instance.getFields();

        // Assertions:
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(2, result.size());
        assertTrue(result instanceof COSArrayList);
        assertTrue(result.get(0) instanceof FDFField);
        assertTrue(result.get(1) instanceof FDFField);
    }
}