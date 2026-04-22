package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDDocumentNameDictionary_getDests_Test {

    private PDDocumentNameDictionary documentNameDictionary;
    private COSDictionary nameDictionary;
    private PDDocumentCatalog catalog; // Changed to PDDocumentCatalog

    @BeforeEach
    void setUp() {
        // Initialize the dictionaries and the document name dictionary
        nameDictionary = new COSDictionary();
        catalog = new PDDocumentCatalog(new COSDictionary()); // Create a new PDDocumentCatalog
        documentNameDictionary = new PDDocumentNameDictionary(nameDictionary, catalog);
    }

    @Test
    void testGetDests_WhenDestsInNameDictionary_ReturnsDestinationNameTreeNode() {
        // Arrange
        COSDictionary destsDictionary = new COSDictionary();
        nameDictionary.setItem(COSName.DESTS, destsDictionary);

        // Act
        PDDestinationNameTreeNode result = documentNameDictionary.getDests();

        // Assert
        assertNotNull(result, "Expected a non-null PDDestinationNameTreeNode when Dests is present in name dictionary.");
    }

    @Test
    void testGetDests_WhenDestsInCatalog_ReturnsDestinationNameTreeNode() {
        // Arrange
        COSDictionary destsDictionary = new COSDictionary();
        catalog.getCOSObject().setItem(COSName.DESTS, destsDictionary); // Set dests in the catalog

        // Act
        PDDestinationNameTreeNode result = documentNameDictionary.getDests();

        // Assert
        assertNotNull(result, "Expected a non-null PDDestinationNameTreeNode when Dests is present in catalog.");
    }

    @Test
    void testGetDests_WhenNoDests_ReturnsNull() {
        // Act
        PDDestinationNameTreeNode result = documentNameDictionary.getDests();

        // Assert
        assertNull(result, "Expected null when there are no Dests in either name dictionary or catalog.");
    }
}