package org.apache.pdfbox.pdfparser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDFXRefStream_addTrailerInfo_Test {

    private PDFXRefStream pdfXRefStream;
    private COSDictionary trailerDict;

    @BeforeEach
    void setUp() {
        // Create a COSDocument instance (assuming a default constructor is available)
        COSDocument cosDocument = new COSDocument();
        pdfXRefStream = new PDFXRefStream(cosDocument);
        trailerDict = new COSDictionary();
    }

    @Test
    void testAddTrailerInfo_withValidKeys() {
        // Arrange
        trailerDict.setItem(COSName.getPDFName("Info"), COSName.getPDFName("Sample Info"));
        trailerDict.setItem(COSName.getPDFName("Root"), COSName.getPDFName("Sample Root"));
        trailerDict.setItem(COSName.getPDFName("Encrypt"), COSName.getPDFName("Sample Encrypt"));
        trailerDict.setItem(COSName.getPDFName("ID"), COSName.getPDFName("Sample ID"));
        trailerDict.setItem(COSName.getPDFName("Prev"), COSName.getPDFName("Sample Prev"));

        // Act
        pdfXRefStream.addTrailerInfo(trailerDict);

        // Assert
        assertEquals("Sample Info", pdfXRefStream.getItem(COSName.getPDFName("Info")).getName());
        assertEquals("Sample Root", pdfXRefStream.getItem(COSName.getPDFName("Root")).getName());
        assertEquals("Sample Encrypt", pdfXRefStream.getItem(COSName.getPDFName("Encrypt")).getName());
        assertEquals("Sample ID", pdfXRefStream.getItem(COSName.getPDFName("ID")).getName());
        assertEquals("Sample Prev", pdfXRefStream.getItem(COSName.getPDFName("Prev")).getName());
    }

    @Test
    void testAddTrailerInfo_withNoValidKeys() {
        // Arrange
        trailerDict.setItem(COSName.getPDFName("INVALID_KEY"), COSName.getPDFName("Invalid Value"));

        // Act
        pdfXRefStream.addTrailerInfo(trailerDict);

        // Assert
        assertTrue(pdfXRefStream.getItem(COSName.getPDFName("INVALID_KEY")) == null);
    }
}