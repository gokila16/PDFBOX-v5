package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDDestinationNameTreeNode;

public class PDDocumentNameDictionary_getDestsTest
{
    @Test
    public void getDests_nameDictionaryHasDests_returnsTreeNode() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalog);
        COSDictionary namesTreeDict = catalog.getNames().getCOSDictionary();
        COSDictionary expectedDestsDict = new COSDictionary();
        namesTreeDict.setItem(COSName.DESTS, expectedDestsDict);

        // Method calls:
        PDDestinationNameTreeNode result = instance.getDests();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDDestinationNameTreeNode.class, result);
    }

    @Test
    public void getDests_catalogHasDests_returnsTreeNode() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalog);
        // nameDictionary (catalog.getNames().getCOSDictionary()) is empty by default, so getCOSDictionary(COSName.DESTS) will return null.
        COSDictionary catalogDict = catalog.getCOSObject();
        COSDictionary expectedDestsDict = new COSDictionary();
        catalogDict.setItem(COSName.DESTS, expectedDestsDict);

        // Method calls:
        PDDestinationNameTreeNode result = instance.getDests();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDDestinationNameTreeNode.class, result);
    }

    @Test
    public void getDests_neitherHasDests_returnsNull() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalog);
        // nameDictionary (catalog.getNames().getCOSDictionary()) is empty by default.
        // catalog.getCOSObject() is also empty by default.

        // Method calls:
        PDDestinationNameTreeNode result = instance.getDests();

        // Assertions:
        Assertions.assertNull(result);
    }
}