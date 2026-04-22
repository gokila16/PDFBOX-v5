package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDOutputIntent;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDDocumentCatalog_addOutputIntent_Test {

    private PDDocumentCatalog documentCatalog;
    private PDOutputIntent outputIntent;

    @BeforeEach
    void setUp() {
        // Initialize the PDDocument and PDDocumentCatalog before each test
        PDDocument document = new PDDocument();
        documentCatalog = document.getDocumentCatalog();
        outputIntent = new PDOutputIntent("someOutputIntent", "someColorSpace");
    }

    @Test
    void testAddOutputIntent_whenNoOutputIntentsExist() {
        // Act: Add the output intent to the document catalog
        documentCatalog.addOutputIntent(outputIntent);

        // Assert: Verify that the output intent was added correctly
        COSArray outputIntentsArray = documentCatalog.getCOSObject().getCOSArray(COSName.OUTPUT_INTENTS);
        assertEquals(1, outputIntentsArray.size(), "Output intents array should contain one element.");
        assertEquals(outputIntent.getCOSObject(), outputIntentsArray.get(0), "The added output intent should match the expected output intent.");
    }

    @Test
    void testAddOutputIntent_whenOutputIntentsExist() {
        // Arrange: Add an initial output intent
        PDOutputIntent initialOutputIntent = new PDOutputIntent("initialOutputIntent", "initialColorSpace");
        documentCatalog.addOutputIntent(initialOutputIntent);

        // Act: Add a new output intent
        documentCatalog.addOutputIntent(outputIntent);

        // Assert: Verify that both output intents are present
        COSArray outputIntentsArray = documentCatalog.getCOSObject().getCOSArray(COSName.OUTPUT_INTENTS);
        assertEquals(2, outputIntentsArray.size(), "Output intents array should contain two elements.");
        assertEquals(initialOutputIntent.getCOSObject(), outputIntentsArray.get(0), "The first output intent should match the initial output intent.");
        assertEquals(outputIntent.getCOSObject(), outputIntentsArray.get(1), "The second output intent should match the expected output intent.");
    }
}