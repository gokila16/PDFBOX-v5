package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFDictionary_getPages_Test {

    @Test
    public void happyPathGetPages() throws IOException {
        COSArray pageArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.PAGES, pageArray);
        FDFDictionary instance = new FDFDictionary();
        instance.setItem(COSName.PAGES, (COSObjectable) cosDictionary);
        List<FDFPage> pages = instance.getPages();
        Assertions.assertNotNull(pages);
        Assertions.assertFalse(pages.isEmpty());
    }

    @Test
    public void emptyPagesArray() throws IOException {
        COSArray pageArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.PAGES, pageArray);
        FDFDictionary instance = new FDFDictionary();
        instance.setItem(COSName.PAGES, (COSObjectable) cosDictionary);
        List<FDFPage> pages = instance.getPages();
        Assertions.assertNull(pages);
    }

    @Test
    public void nullPagesArray() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        FDFDictionary instance = new FDFDictionary();
        instance.setItem(COSName.PAGES, (COSObjectable) cosDictionary);
        List<FDFPage> pages = instance.getPages();
        Assertions.assertNull(pages);
    }
}