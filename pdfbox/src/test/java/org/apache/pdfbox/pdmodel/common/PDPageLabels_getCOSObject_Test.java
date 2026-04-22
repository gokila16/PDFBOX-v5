package org.apache.pdfbox.pdmodel.common;

import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class PDPageLabels_getCOSObject_Test {

    @Test
    void getCOSObject_emptyLabelsMap() throws Exception {
        // Scenario: Verify `getCOSObject()` returns a dictionary with an empty `COSArray` for `COSName.NUMS` when the internal `labels` map is empty.
        // Covers branches: Branch 1 (labels map is empty, loop body does not execute)
        // Setup:
        // The original test relied on the default constructor leaving the labels map empty.
        // To ensure the labels map is empty for the test, we construct PDPageLabels with an empty COSDictionary.
        COSDictionary initialDict = new COSDictionary();
        PDPageLabels instance = new PDPageLabels((PDDocument) null, initialDict);

        // Method calls:
        COSBase result = instance.getCOSObject();

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof COSDictionary);
        COSDictionary dict = (COSDictionary) result;
        // Replaced COSDictionary.getItem with COSDictionary.getCOSArray as per allowed signatures
        COSArray numsEntry = dict.getCOSArray(COSName.NUMS);
        assertNotNull(numsEntry);
        assertTrue(numsEntry instanceof COSArray);
        COSArray arr = (COSArray) numsEntry;
        // Verify the array is empty. COSArray.getObject(int index) returns null for out-of-bounds indices.
        assertNull(arr.getObject(0));
    }

    @Test
    void getCOSObject_singleEntryLabelsMap() throws Exception {
        // Scenario: Verify `getCOSObject()` returns a dictionary with a `COSArray` containing one key-value pair when the internal `labels` map has a single entry.
        // Covers branches: Branch 1 (labels map is not empty, loop body executes)
        // Setup:
        // The previous test assumed an `addLabel` method, which does not exist in the public API.
        // Instead, we construct a COSDictionary representing the desired labels and pass it to the PDPageLabels constructor.
        // The error indicated that PDPageLabelRange.<init>(COSInteger) was called, but PDPageLabelRange expects a COSDictionary.
        // We need to provide a COSDictionary for the label range.
        COSArray initialNumsArray = new COSArray();
        initialNumsArray.add(COSInteger.get(1)); // Page index
        COSDictionary labelRangeDict = new COSDictionary();
        labelRangeDict.setItem(COSName.S, COSName.D); // Example: Set style to Decimal
        initialNumsArray.add(labelRangeDict); // Add the dictionary for the label range

        COSDictionary initialDict = new COSDictionary();
        initialDict.setItem(COSName.NUMS, initialNumsArray);
        PDPageLabels instance = new PDPageLabels((PDDocument) null, initialDict);

        // Method calls:
        COSBase result = instance.getCOSObject();

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof COSDictionary);
        COSDictionary dict = (COSDictionary) result;
        // Replaced COSDictionary.getItem with COSDictionary.getCOSArray as per allowed signatures
        COSArray numsEntry = dict.getCOSArray(COSName.NUMS);
        assertNotNull(numsEntry);
        assertTrue(numsEntry instanceof COSArray);
        COSArray arr = (COSArray) numsEntry;
        assertEquals(COSInteger.get(1), arr.getObject(0));
        assertTrue(arr.getObject(1) instanceof COSDictionary);
        COSDictionary actualLabelDict = (COSDictionary) arr.getObject(1);
        assertEquals(COSName.D, actualLabelDict.getCOSName(COSName.S));
        // Verify the array does not have more elements than expected. COSArray.getObject(int index) returns null for out-of-bounds indices.
        assertNull(arr.getObject(2));
    }

    @Test
    void getCOSObject_multipleEntriesLabelsMap() throws Exception {
        // Scenario: Verify `getCOSObject()` returns a dictionary with a `COSArray` containing multiple key-value pairs in correct order when the internal `labels` map has multiple entries.
        // Covers branches: Branch 1 (labels map is not empty, loop body executes)
        // Setup:
        // The previous test assumed an `addLabel` method, which does not exist in the public API.
        // Instead, we construct a COSDictionary representing the desired labels and pass it to the PDPageLabels constructor.
        // The error indicated that PDPageLabelRange.<init>(COSInteger) was called, but PDPageLabelRange expects a COSDictionary.
        // We need to provide COSDictionary objects for the label ranges.
        COSArray initialNumsArray = new COSArray();
        initialNumsArray.add(COSInteger.get(1));
        COSDictionary labelRangeDict1 = new COSDictionary();
        labelRangeDict1.setItem(COSName.S, COSName.D); // Decimal style
        initialNumsArray.add(labelRangeDict1);

        initialNumsArray.add(COSInteger.get(5));
        COSDictionary labelRangeDict2 = new COSDictionary();
        labelRangeDict2.setItem(COSName.S, COSName.R); // Roman numerals style
        initialNumsArray.add(labelRangeDict2);

        initialNumsArray.add(COSInteger.get(10));
        COSDictionary labelRangeDict3 = new COSDictionary();
        labelRangeDict3.setItem(COSName.S, COSName.A); // Alphabetic style
        initialNumsArray.add(labelRangeDict3);

        COSDictionary initialDict = new COSDictionary();
        initialDict.setItem(COSName.NUMS, initialNumsArray);
        PDPageLabels instance = new PDPageLabels((PDDocument) null, initialDict);

        // Method calls:
        COSBase result = instance.getCOSObject();

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof COSDictionary);
        COSDictionary dict = (COSDictionary) result;
        // Replaced COSDictionary.getItem with COSDictionary.getCOSArray as per allowed signatures
        COSArray numsEntry = dict.getCOSArray(COSName.NUMS);
        assertNotNull(numsEntry);
        assertTrue(numsEntry instanceof COSArray);
        COSArray arr = (COSArray) numsEntry;
        assertEquals(COSInteger.get(1), arr.getObject(0));
        assertTrue(arr.getObject(1) instanceof COSDictionary);
        COSDictionary actualLabelDict1 = (COSDictionary) arr.getObject(1);
        assertEquals(COSName.D, actualLabelDict1.getCOSName(COSName.S));

        assertEquals(COSInteger.get(5), arr.getObject(2));
        assertTrue(arr.getObject(3) instanceof COSDictionary);
        COSDictionary actualLabelDict2 = (COSDictionary) arr.getObject(3);
        assertEquals(COSName.R, actualLabelDict2.getCOSName(COSName.S));

        assertEquals(COSInteger.get(10), arr.getObject(4));
        assertTrue(arr.getObject(5) instanceof COSDictionary);
        COSDictionary actualLabelDict3 = (COSDictionary) arr.getObject(5);
        assertEquals(COSName.A, actualLabelDict3.getCOSName(COSName.S));
        // Verify the array does not have more elements than expected. COSArray.getObject(int index) returns null for out-of-bounds indices.
        assertNull(arr.getObject(6));
    }
}