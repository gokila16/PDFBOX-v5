package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Assertions.assertNotNull;

public class FDFPage_getPageInfo_Test {

    @Test
    void getPageInfo_noPageInfoDictionary() throws Exception {
        // Setup: FDFPage instance = new FDFPage(); (The FDFPage instance is implicitly configured such that its internal `page` field's `getCOSDictionary(COSName.INFO)` method returns null.)
        // The default constructor of FDFPage creates an internal COSDictionary that is initially empty.
        // An empty COSDictionary will return null when getCOSDictionary(COSName.INFO) is called on it.
        org.apache.pdfbox.pdmodel.fdf.FDFPage instance = new org.apache.pdfbox.pdmodel.fdf.FDFPage();

        // Method calls: FDFPageInfo result = instance.getPageInfo()
        org.apache.pdfbox.pdmodel.fdf.FDFPageInfo result = instance.getPageInfo();

        // Assertions: assertNull(result)
        assertNull(result);
    }

    @Test
    void getPageInfo_pageInfoDictionaryExists() throws Exception {
        // Setup: FDFPage instance = new FDFPage(); (The FDFPage instance is implicitly configured such that its internal `page` field's `getCOSDictionary(COSName.INFO)` method returns a non-null COSDictionary.)
        // The default constructor creates an FDFPage with an empty internal COSDictionary.
        // We need to manually add a COSDictionary for COSName.INFO to its internal dictionary.
        org.apache.pdfbox.pdmodel.fdf.FDFPage instance = new org.apache.pdfbox.pdmodel.fdf.FDFPage();

        // Get the internal COSDictionary of the FDFPage instance.
        // FDFPage extends PDPage, which provides getCOSObject() to access its underlying dictionary.
        org.apache.pdfbox.cos.COSDictionary pageDict = instance.getCOSObject();

        // Create a new COSDictionary to serve as the INFO dictionary.
        org.apache.pdfbox.cos.COSDictionary infoDict = new org.apache.pdfbox.cos.COSDictionary();

        // Set the INFO dictionary into the page's dictionary using COSName.INFO.
        pageDict.setItem(org.apache.pdfbox.cos.COSName.INFO, infoDict);

        // Method calls: FDFPageInfo result = instance.getPageInfo()
        org.apache.pdfbox.pdmodel.fdf.FDFPageInfo result = instance.getPageInfo();

        // Assertions: assertNotNull(result)
        assertNotNull(result);
    }
}