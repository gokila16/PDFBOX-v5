package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_getDocumentInformation_Test {

    @Test
    public void getDocumentInformation_happyPath() throws IOException {
        COSDictionary existingInfoDic = new COSDictionary();
        COSDictionary trailer = new COSDictionary();
        trailer.setItem(COSName.INFO, existingInfoDic);
        PDDocument document = new PDDocument(new COSDocument(trailer)); // Corrected line
        PDDocumentInformation expectedInfo = new PDDocumentInformation(existingInfoDic);
        PDDocumentInformation actualInfo = document.getDocumentInformation();
        Assertions.assertNotNull(actualInfo);
        Assertions.assertEquals(expectedInfo, actualInfo);
    }

    @Test
    public void getDocumentInformation_emptyInfoDictionary() throws IOException {
        COSDictionary trailer = new COSDictionary();
        PDDocument document = new PDDocument(new COSDocument(trailer)); // Corrected line
        PDDocumentInformation actualInfo = document.getDocumentInformation();
        Assertions.assertNotNull(actualInfo);
        Assertions.assertTrue(actualInfo.getMetadataKeys().isEmpty());
    }

    @Test
    public void getDocumentInformation_nullTrailer() throws Exception {
        PDDocument document = new PDDocument((COSDictionary) null); // Assuming constructor allows null for trailer
        Assertions.assertThrows(NullPointerException.class, () -> document.getDocumentInformation());
    }
}