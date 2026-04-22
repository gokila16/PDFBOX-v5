package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase; // Required for casting the result of getDictionaryObject

public class PDDocument_getDocumentInformation_Test {

    @Test
    public void getDocumentInformationInitializesWhenNoInfoDictionaryExists() throws Exception {
        // Setup:
        COSDocument cosDocument = new COSDocument();
        COSDictionary trailer = new COSDictionary();
        cosDocument.setTrailer(trailer);
        PDDocument pdDocument = new PDDocument(cosDocument);

        // Method calls:
        PDDocumentInformation result1 = pdDocument.getDocumentInformation();
        PDDocumentInformation result2 = pdDocument.getDocumentInformation();

        // Assertions:
        Assertions.assertNotNull(result1);
        // Replaced hallucinated method with an allowed alternative
        COSBase infoBase = trailer.getDictionaryObject(COSName.INFO, (COSName) null);
        Assertions.assertNotNull(infoBase);
        Assertions.assertTrue(infoBase instanceof COSDictionary); // Ensure it's a dictionary
        Assertions.assertSame(result1, result2);
    }

    @Test
    public void getDocumentInformationUsesExistingInfoDictionary() throws Exception {
        // Setup:
        COSDictionary existingInfoDic = new COSDictionary();
        COSDictionary trailer = new COSDictionary();
        trailer.setItem(COSName.INFO, existingInfoDic);
        COSDocument cosDocument = new COSDocument();
        cosDocument.setTrailer(trailer);
        PDDocument pdDocument = new PDDocument(cosDocument);

        // Method calls:
        PDDocumentInformation result1 = pdDocument.getDocumentInformation();
        PDDocumentInformation result2 = pdDocument.getDocumentInformation();

        // Assertions:
        Assertions.assertNotNull(result1);
        // Replaced hallucinated method with an allowed alternative
        COSBase infoBase = trailer.getDictionaryObject(COSName.INFO, (COSName) null);
        Assertions.assertNotNull(infoBase);
        Assertions.assertSame(existingInfoDic, infoBase);
        Assertions.assertSame(result1, result2);
    }
}