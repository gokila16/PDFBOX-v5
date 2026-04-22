package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class COSWriter_write_1_Test {

    @Test
    void testWrite_WithValidDocument_ShouldWriteSuccessfully() throws IOException {
        // Arrange
        PDDocument mockDocument = new PDDocument();
        COSWriter cosWriter = new COSWriter(new java.io.ByteArrayOutputStream()); // Provide a valid constructor argument

        // Act
        cosWriter.write(mockDocument, null); // Passing null for SignatureInterface

        // Assert
        COSDocument cosDoc = mockDocument.getDocument();
        COSDictionary trailer = cosDoc.getTrailer();
        COSBase idBase = trailer.getDictionaryObject(COSName.ID);
        
        // Verify that the ID array is set correctly
        assertNotNull(idBase, "ID should not be null after writing the document");
        assertTrue(idBase instanceof COSArray, "ID should be an instance of COSArray");
        COSArray idArray = (COSArray) idBase;
        assertEquals(2, idArray.size(), "ID array should contain two elements");
    }
}