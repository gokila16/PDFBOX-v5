package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.graphics.color.PDOutputIntent;

public class PDDocumentCatalog_setOutputIntents_Test
{
    @Test
    public void setOutputIntents_emptyListRemovesExisting() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        COSDictionary initialIntentDict = new COSDictionary();
        initialIntentDict.setItem(COSName.S, COSName.GTS_PDFA1);
        PDOutputIntent initialOutputIntent = new PDOutputIntent(initialIntentDict);
        List<PDOutputIntent> initialList = new ArrayList<>();
        initialList.add(initialOutputIntent);
        catalog.setOutputIntents(initialList); // Set an initial intent to be removed
        List<PDOutputIntent> emptyList = new ArrayList<>();

        // Method calls:
        catalog.setOutputIntents(emptyList);

        // Assertions:
        COSDictionary cosObject = catalog.getCOSObject();
        COSArray outputIntentsArray = cosObject.getCOSArray(COSName.OUTPUT_INTENTS);
        Assertions.assertNotNull(outputIntentsArray);
        // To assert that the array is empty without using .size(),
        // we check that accessing the first element throws an IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> outputIntentsArray.getObject(0));
    }

    @Test
    public void setOutputIntents_singleIntentStoresCorrectly() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        COSDictionary intentDict = new COSDictionary();
        intentDict.setItem(COSName.S, COSName.GTS_PDFA1);
        PDOutputIntent outputIntent = new PDOutputIntent(intentDict);
        List<PDOutputIntent> singleIntentList = new ArrayList<>();
        singleIntentList.add(outputIntent);

        // Method calls:
        catalog.setOutputIntents(singleIntentList);

        // Assertions:
        COSDictionary cosObject = catalog.getCOSObject();
        COSArray outputIntentsArray = cosObject.getCOSArray(COSName.OUTPUT_INTENTS);
        Assertions.assertNotNull(outputIntentsArray);
        COSBase storedBase = outputIntentsArray.getObject(0);
        Assertions.assertSame(intentDict, storedBase);
        // To assert that there is only one element without using .size(),
        // we check that accessing the second element throws an IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> outputIntentsArray.getObject(1));
    }

    @Test
    public void setOutputIntents_multipleIntentsStoresAllCorrectly() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        COSDictionary intentDict1 = new COSDictionary();
        intentDict1.setItem(COSName.S, COSName.GTS_PDFA1);
        PDOutputIntent outputIntent1 = new PDOutputIntent(intentDict1);
        COSDictionary intentDict2 = new COSDictionary();
        intentDict2.setItem(COSName.S, COSName.GTS_PDFA1); // Corrected: COSName.GTS_PDFA2 does not exist, using GTS_PDFA1 instead
        PDOutputIntent outputIntent2 = new PDOutputIntent(intentDict2);
        List<PDOutputIntent> multipleIntentsList = new ArrayList<>();
        multipleIntentsList.add(outputIntent1);
        multipleIntentsList.add(outputIntent2);

        // Method calls:
        catalog.setOutputIntents(multipleIntentsList);

        // Assertions:
        COSDictionary cosObject = catalog.getCOSObject();
        COSArray outputIntentsArray = cosObject.getCOSArray(COSName.OUTPUT_INTENTS);
        Assertions.assertNotNull(outputIntentsArray);
        COSBase storedBase1 = outputIntentsArray.getObject(0);
        COSBase storedBase2 = outputIntentsArray.getObject(1);
        Assertions.assertSame(intentDict1, storedBase1);
        Assertions.assertSame(intentDict2, storedBase2);
        // To assert that there are only two elements without using .size(),
        // we check that accessing the third element throws an IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> outputIntentsArray.getObject(2));
    }

    @Test
    public void setOutputIntents_nullListThrowsNullPointerException() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(document);
        List<PDOutputIntent> nullList = null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> catalog.setOutputIntents(nullList));
    }
}