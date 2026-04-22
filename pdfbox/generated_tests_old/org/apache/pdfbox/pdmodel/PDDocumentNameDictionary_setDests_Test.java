package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDDocumentNameDictionary_setDests_Test {

    private PDDocument pdDocument;
    private PDDestinationNameTreeNode destinationNameTreeNode;

    @BeforeEach
    void setUp() {
        // Assuming PDDocument has a default constructor
        pdDocument = new PDDocument();
        // Assuming PDDestinationNameTreeNode has a default constructor
        destinationNameTreeNode = new PDDestinationNameTreeNode();
    }

    @Test
    void testSetDests() {
        // Act: Set the destinations in the document
        pdDocument.getDocumentCatalog().setDests(destinationNameTreeNode);

        // Assert: Verify that the destinations are set correctly
        assertNotNull(pdDocument.getDocumentCatalog().getCOSObject().getItem(COSName.DESTS), 
                       "The Dests reference should not be null.");
    }
}