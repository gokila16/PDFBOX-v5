package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDViewportDictionary;

public class PDPage_setViewports_Test
{
    @Test
    public void setViewports_nullList_removesEntry() throws Exception
    {
        // Setup:
        PDPage page = new PDPage();
        PDViewportDictionary viewport1 = new PDViewportDictionary();
        List<PDViewportDictionary> initialViewports = new ArrayList<>();
        initialViewports.add(viewport1);
        COSArray initialArray = new COSArray(initialViewports);
        COSDictionary dictionary = page.getCOSObject();
        dictionary.setItem(COSName.VP, initialArray);

        // Method calls:
        page.setViewports(null);

        // Assertions:
        COSDictionary dictionary2 = page.getCOSObject();
        Assertions.assertFalse(dictionary2.containsKey(COSName.VP));
    }

    @Test
    public void setViewports_emptyList_setsEmptyArray() throws Exception
    {
        // Setup:
        PDPage page = new PDPage();
        List<PDViewportDictionary> viewports = new ArrayList<>();

        // Method calls:
        page.setViewports(viewports);

        // Assertions:
        COSDictionary dictionary = page.getCOSObject();
        Assertions.assertTrue(dictionary.containsKey(COSName.VP));
        COSBase cosBase = dictionary.getItem(COSName.VP);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray actualArray = (COSArray) cosBase;
        // Assert that the array is empty by checking that accessing the first element throws IndexOutOfBoundsException
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualArray.getObject(0));
    }

    @Test
    public void setViewports_nonEmptyList_setsArrayWithViewports() throws Exception
    {
        // Setup:
        PDPage page = new PDPage();
        PDViewportDictionary viewport1 = new PDViewportDictionary();
        PDViewportDictionary viewport2 = new PDViewportDictionary();
        List<PDViewportDictionary> viewports = new ArrayList<>();
        viewports.add(viewport1);
        viewports.add(viewport2);

        // Method calls:
        page.setViewports(viewports);

        // Assertions:
        COSDictionary dictionary = page.getCOSObject();
        Assertions.assertTrue(dictionary.containsKey(COSName.VP));
        COSBase cosBase = dictionary.getItem(COSName.VP);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSArray);
        COSArray actualArray = (COSArray) cosBase;
        // Assert that the array has exactly 2 elements
        Assertions.assertNotNull(actualArray.getObject(0));
        Assertions.assertNotNull(actualArray.getObject(1));
        // Assert that accessing the third element (index 2) throws IndexOutOfBoundsException,
        // indicating there are only 2 elements.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualArray.getObject(2));
        Assertions.assertSame(viewport1.getCOSObject(), actualArray.getObject(0));
        Assertions.assertSame(viewport2.getCOSObject(), actualArray.getObject(1));
    }
}