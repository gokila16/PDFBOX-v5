package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.PDPageTree;

public class PDPage_getResources_Test {

    @Test
    public void getResources_firstCall_resourcesPresentAsDictionary() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSDictionary resourcesDictionary = new COSDictionary();
        pageDictionary.setItem(COSName.RESOURCES, resourcesDictionary);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        PDResources result = page.getResources();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDResources.class, result);
    }

    @Test
    public void getResources_firstCall_resourcesPresentAsNonDictionaryCOSBase() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSArray resourcesArray = new COSArray();
        pageDictionary.setItem(COSName.RESOURCES, resourcesArray);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        PDResources result = page.getResources();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getResources_firstCall_resourcesNotPresent() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        PDResources result = page.getResources();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getResources_subsequentCall_resourcesAlreadyInitialized() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSDictionary resourcesDictionary = new COSDictionary();
        pageDictionary.setItem(COSName.RESOURCES, resourcesDictionary);
        PDPage page = new PDPage(pageDictionary);
        PDResources firstResult = page.getResources(); // Initialize pageResources

        // Method calls:
        PDResources secondResult = page.getResources();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}