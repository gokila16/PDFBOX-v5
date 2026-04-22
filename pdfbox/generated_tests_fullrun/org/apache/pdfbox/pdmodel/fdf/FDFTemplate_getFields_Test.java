package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FDFTemplate_getFields_Test {

    @Test
    void getFieldsReturnsNullWhenNoFieldsArray() throws Exception {
        // Setup:
        FDFTemplate instance = new FDFTemplate();
        // Assumption: FDFTemplate extends COSDictionary, and its getCOSArray(COSName.FIELDS)
        // returns null if the key is not present, which is the default behavior for COSDictionary.

        // Method calls:
        List<FDFField> result = instance.getFields();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getFieldsReturnsEmptyListWhenFieldsArrayIsEmpty() throws Exception {
        // Setup:
        FDFTemplate instance = new FDFTemplate();
        COSDictionary templateDict = instance.getCOSObject(); // Corrected: FDFTemplate wraps a COSDictionary, it doesn't extend it.
        COSArray emptyArray = new COSArray();
        templateDict.setItem(COSName.FIELDS, emptyArray);

        // Method calls:
        List<FDFField> result = instance.getFields();

        // Assertions:
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertTrue(result instanceof COSArrayList);
    }

    @Test
    void getFieldsReturnsListWithOneField() throws Exception {
        // Setup:
        FDFTemplate instance = new FDFTemplate();
        COSDictionary templateDict = instance.getCOSObject(); // Corrected: FDFTemplate wraps a COSDictionary, it doesn't extend it.
        COSDictionary fieldDictionary = new COSDictionary();
        COSArray arrayWithOneField = new COSArray();
        arrayWithOneField.add(fieldDictionary);
        templateDict.setItem(COSName.FIELDS, arrayWithOneField);

        // Method calls:
        List<FDFField> result = instance.getFields();

        // Assertions:
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result instanceof COSArrayList);
        assertTrue(result.get(0) instanceof FDFField);
    }

    @Test
    void getFieldsReturnsListWithMultipleFields() throws Exception {
        // Setup:
        FDFTemplate instance = new FDFTemplate();
        COSDictionary templateDict = instance.getCOSObject(); // Corrected: FDFTemplate wraps a COSDictionary, it doesn't extend it.
        COSDictionary fieldDictionary1 = new COSDictionary();
        COSDictionary fieldDictionary2 = new COSDictionary();
        COSArray arrayWithMultipleFields = new COSArray();
        arrayWithMultipleFields.add(fieldDictionary1);
        arrayWithMultipleFields.add(fieldDictionary2);
        templateDict.setItem(COSName.FIELDS, arrayWithMultipleFields);

        // Method calls:
        List<FDFField> result = instance.getFields();

        // Assertions:
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result instanceof COSArrayList);
        assertTrue(result.get(0) instanceof FDFField);
        assertTrue(result.get(1) instanceof FDFField);
    }
}