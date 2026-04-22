package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PDDocument_getDocumentInformation_Test {

    private PDDocument pdDocument;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument instance before each test
        pdDocument = new PDDocument();
    }

    @Test
    void testGetDocumentInformation_WhenInfoDictionaryIsNull_ShouldCreateNewInfoDictionary() {
        // Act
        PDDocumentInformation documentInformation = pdDocument.getDocumentInformation();

        // Assert
        assertNotNull(documentInformation, "Document information should not be null");
        assertNotNull(documentInformation.getCOSObject(), "COSObject of document information should not be null");
        assertEquals(0, documentInformation.getCOSObject().size(), "Newly created info dictionary should be empty");
    }

    @Test
    void testGetDocumentInformation_WhenInfoDictionaryExists_ShouldReturnExistingInfoDictionary() {
        // Arrange
        COSDictionary existingInfoDic = new COSDictionary();
        existingInfoDic.setString(COSName.TITLE, "Sample Title");
        pdDocument.getDocument().getTrailer().setItem(COSName.INFO, existingInfoDic);

        // Act
        PDDocumentInformation documentInformation = pdDocument.getDocumentInformation();

        // Assert
        assertNotNull(documentInformation, "Document information should not be null");
        assertEquals("Sample Title", documentInformation.getTitle(), "Title should match the existing info dictionary");
    }
}