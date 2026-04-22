package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead;
import org.apache.pdfbox.pdmodel.PDPage;

public class PDPage_getThreadBeads_Test
{
    @Test
    public void getThreadBeads_noBeadsEntry_returnsEmptyList() throws Exception
    {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        List<PDThreadBead> result = page.getThreadBeads();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getThreadBeads_emptyBeadsArray_returnsEmptyList() throws Exception
    {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSArray emptyBeadsArray = new COSArray();
        pageDictionary.setItem(COSName.B, emptyBeadsArray);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        List<PDThreadBead> result = page.getThreadBeads();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getThreadBeads_withValidThreadBeads_returnsListOfPDThreadBeads() throws Exception
    {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSArray beadsArray = new COSArray();
        COSDictionary beadDict1 = new COSDictionary();
        COSDictionary beadDict2 = new COSDictionary();
        beadsArray.add(beadDict1);
        beadsArray.add(beadDict2);
        pageDictionary.setItem(COSName.B, beadsArray);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        List<PDThreadBead> result = page.getThreadBeads();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertNotNull(result.get(0));
        Assertions.assertTrue(result.get(0) instanceof PDThreadBead);
        Assertions.assertNotNull(result.get(1));
        Assertions.assertTrue(result.get(1) instanceof PDThreadBead);
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getThreadBeads_withMixedContent_returnsListOfPDThreadBeadsAndNulls() throws Exception
    {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSArray beadsArray = new COSArray();
        COSDictionary beadDict1 = new COSDictionary();
        COSArray nonDictObject = new COSArray(); // A non-dictionary COSBase
        beadsArray.add(beadDict1);
        beadsArray.add((COSBase) null); // Explicitly add a null COSBase
        beadsArray.add(nonDictObject);
        pageDictionary.setItem(COSName.B, beadsArray);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        List<PDThreadBead> result = page.getThreadBeads();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        Assertions.assertNotNull(result.get(0));
        Assertions.assertTrue(result.get(0) instanceof PDThreadBead);
        Assertions.assertEquals(null, result.get(1)); // Expect null for the null COSBase
        Assertions.assertEquals(null, result.get(2)); // Expect null for the non-dictionary COSArray
        Assertions.assertTrue(result instanceof COSArrayList);
    }
}