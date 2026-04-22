package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.graphics.color.PDOutputIntent;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDDocumentCatalog_getOutputIntents_Test {

    @Test
    void getOutputIntents_noOutputIntents_nullArray() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(pdDocument);
        // The root dictionary will not have COSName.OUTPUT_INTENTS set, so getCOSArray will return null.

        // Method calls:
        List<PDOutputIntent> result = catalog.getOutputIntents();

        // Assertions:
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    @Test
    void getOutputIntents_noOutputIntents_emptyArray() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(pdDocument);
        COSDictionary rootDictionary = catalog.getCOSObject();
        COSArray outputIntentsArray = new COSArray();
        rootDictionary.setItem(COSName.OUTPUT_INTENTS, outputIntentsArray);

        // Method calls:
        List<PDOutputIntent> result = catalog.getOutputIntents();

        // Assertions:
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    @Test
    void getOutputIntents_singleDirectOutputIntent() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(pdDocument);
        COSDictionary rootDictionary = catalog.getCOSObject();
        COSArray outputIntentsArray = new COSArray();
        COSDictionary intentDictionary = new COSDictionary();
        outputIntentsArray.add(intentDictionary);
        rootDictionary.setItem(COSName.OUTPUT_INTENTS, outputIntentsArray);

        // Method calls:
        List<PDOutputIntent> result = catalog.getOutputIntents();

        // Assertions:
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0) instanceof PDOutputIntent);
    }

    @Test
    void getOutputIntents_singleWrappedOutputIntent() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(pdDocument);
        COSDictionary rootDictionary = catalog.getCOSObject();
        COSArray outputIntentsArray = new COSArray();
        COSDictionary intentDictionary = new COSDictionary();
        COSObject wrappedIntent = new COSObject(intentDictionary);
        outputIntentsArray.add(wrappedIntent);
        rootDictionary.setItem(COSName.OUTPUT_INTENTS, outputIntentsArray);

        // Method calls:
        List<PDOutputIntent> result = catalog.getOutputIntents();

        // Assertions:
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0) instanceof PDOutputIntent);
    }

    @Test
    void getOutputIntents_multipleMixedOutputIntents() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(pdDocument);
        COSDictionary rootDictionary = catalog.getCOSObject();
        COSArray outputIntentsArray = new COSArray();
        COSDictionary intentDictionary1 = new COSDictionary();
        COSDictionary intentDictionary2 = new COSDictionary();
        COSObject wrappedIntent2 = new COSObject(intentDictionary2);
        COSDictionary intentDictionary3 = new COSDictionary();
        outputIntentsArray.add(intentDictionary1);
        outputIntentsArray.add(wrappedIntent2);
        outputIntentsArray.add(intentDictionary3);
        rootDictionary.setItem(COSName.OUTPUT_INTENTS, outputIntentsArray);

        // Method calls:
        List<PDOutputIntent> result = catalog.getOutputIntents();

        // Assertions:
        assertNotNull(result);
        assertEquals(3, result.size());
        assertTrue(result.get(0) instanceof PDOutputIntent);
        assertTrue(result.get(1) instanceof PDOutputIntent);
        assertTrue(result.get(2) instanceof PDOutputIntent);
    }

    @Test
    void getOutputIntents_invalidElementType_throwsClassCastException() {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(pdDocument);
        COSDictionary rootDictionary = catalog.getCOSObject();
        COSArray outputIntentsArray = new COSArray();
        // Replace the hallucinated COSName.getPDFName with an existing COSName constant
        COSName invalidElement = COSName.TYPE; // An element that is not a COSDictionary
        outputIntentsArray.add(invalidElement);
        rootDictionary.setItem(COSName.OUTPUT_INTENTS, outputIntentsArray);

        // Method calls:
        // The method call itself is within the lambda for assertThrows
        
        // Assertions:
        assertThrows(ClassCastException.class, () -> {
            catalog.getOutputIntents();
        });
    }
}