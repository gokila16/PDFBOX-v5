package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FDFDictionary_getPages_Test
{
    @Test
    public void getPagesReturnsNullWhenNoPagesEntry() throws Exception
    {
        FDFDictionary instance = new FDFDictionary();
        List<FDFPage> result = instance.getPages();
        Assertions.assertNull(result);
    }

    @Test
    public void getPagesReturnsEmptyListWhenEmptyPagesArray() throws Exception
    {
        FDFDictionary instance = new FDFDictionary();
        COSArray emptyPageArray = new COSArray();
        instance.setItem(COSName.PAGES, emptyPageArray);
        List<FDFPage> result = instance.getPages();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getPagesReturnsListOfOneFDFPageWhenSinglePageArray() throws Exception
    {
        FDFDictionary instance = new FDFDictionary();
        COSArray pageArray = new COSArray();
        COSDictionary pageDict = new COSDictionary();
        pageArray.add(pageDict);
        instance.setItem(COSName.PAGES, pageArray);
        List<FDFPage> result = instance.getPages();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.get(0) instanceof FDFPage);
        Assertions.assertTrue(result instanceof COSArrayList);
    }

    @Test
    public void getPagesReturnsListOfMultipleFDFPagesWhenMultiplePageArray() throws Exception
    {
        FDFDictionary instance = new FDFDictionary();
        COSArray pageArray = new COSArray();
        COSDictionary pageDict1 = new COSDictionary();
        COSDictionary pageDict2 = new COSDictionary();
        pageArray.add(pageDict1);
        pageArray.add(pageDict2);
        instance.setItem(COSName.PAGES, pageArray);
        List<FDFPage> result = instance.getPages();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.get(0) instanceof FDFPage);
        Assertions.assertTrue(result.get(1) instanceof FDFPage);
        Assertions.assertTrue(result instanceof COSArrayList);
    }
}