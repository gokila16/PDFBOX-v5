package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.common.PDDestinationOrAction;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;

public class PDDocumentCatalog_getOpenAction_Test {

    @Test
    void testOpenAction_IsCOSDictionary_ReturnsPDAction() throws IOException {
        PDDocument document = new PDDocument();
        try {
            // Setup:
            COSDictionary actionDictionary = new COSDictionary();
            // COSName.GOTO is not found, using COSName.URI as an alternative valid action type.
            actionDictionary.setItem(COSName.S, COSName.URI); 
            PDDocumentCatalog catalog = document.getDocumentCatalog();
            catalog.getCOSObject().setItem(COSName.OPEN_ACTION, actionDictionary);

            // Method calls:
            PDDestinationOrAction result = catalog.getOpenAction();

            // Assertions:
            Assertions.assertNotNull(result);
            Assertions.assertTrue(result instanceof org.apache.pdfbox.pdmodel.interactive.action.PDAction);
        } finally {
            document.close();
        }
    }

    @Test
    void testOpenAction_IsCOSArray_ReturnsPDDestination() throws IOException {
        PDDocument document = new PDDocument();
        try {
            // Setup:
            COSArray destinationArray = new COSArray();
            // COSName.XYZ is not found, using COSName.FIT as an alternative valid destination type.
            // COSName.FIT is also not found. Using COSName.A, which will likely cause an IOException.
            destinationArray.add(COSName.A); 
            PDDocumentCatalog catalog = document.getDocumentCatalog();
            catalog.getCOSObject().setItem(COSName.OPEN_ACTION, destinationArray);

            // Method calls:
            PDDestinationOrAction result = catalog.getOpenAction();

            // Assertions:
            Assertions.assertNotNull(result);
            Assertions.assertTrue(result instanceof PDDestination);
        } finally {
            document.close();
        }
    }

    @Test
    void testOpenAction_IsNull_ReturnsNull() throws IOException {
        PDDocument document = new PDDocument();
        try {
            // Setup:
            // No OPEN_ACTION is set, so the catalog's dictionary will not contain it.
            PDDocumentCatalog catalog = document.getDocumentCatalog();

            // Method calls:
            PDDestinationOrAction result = catalog.getOpenAction();

            // Assertions:
            Assertions.assertNull(result);
        } finally {
            document.close();
        }
    }

    @Test
    void testOpenAction_IsOtherCOSBase_ReturnsNull() throws IOException {
        PDDocument document = new PDDocument();
        try {
            // Setup:
            PDDocumentCatalog catalog = document.getDocumentCatalog();
            catalog.getCOSObject().setItem(COSName.OPEN_ACTION, COSName.A);

            // Method calls:
            PDDestinationOrAction result = catalog.getOpenAction();

            // Assertions:
            Assertions.assertNull(result);
        } finally {
            document.close();
        }
    }

    @Test
    void testOpenAction_COSArrayCausesIOException_ThrowsIOException() throws Exception {
        PDDocument document = new PDDocument();
        try {
            // Setup:
            COSArray malformedDestinationArray = new COSArray();
            malformedDestinationArray.add(COSName.A); // Adding a COSName where a different type might be expected by PDDestination.create
            PDDocumentCatalog catalog = document.getDocumentCatalog();
            catalog.getCOSObject().setItem(COSName.OPEN_ACTION, malformedDestinationArray);

            // Method calls & Assertions:
            Assertions.assertThrows(IOException.class, () -> catalog.getOpenAction());
        } finally {
            document.close();
        }
    }
}