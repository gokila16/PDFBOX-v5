package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;

public class PDDocument_getEncryption_Test {

    @Test
    public void getEncryptionReturnsNewInstanceWhenEncryptedAndFirstCall() throws Exception {
        // Setup:
        COSDictionary encryptionDict = new COSDictionary();
        PDDocument pdDocument = new PDDocument(); // Create PDDocument, which internally creates a COSDocument
        COSDocument cosDocument = pdDocument.getDocument(); // Get the internal COSDocument
        cosDocument.setEncryptionDictionary(encryptionDict);

        // Method calls:
        PDEncryption result = pdDocument.getEncryption();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDEncryption.class, result);
    }

    @Test
    public void getEncryptionReturnsSameInstanceOnSubsequentCallsWhenEncrypted() throws Exception {
        // Setup:
        COSDictionary encryptionDict = new COSDictionary();
        PDDocument pdDocument = new PDDocument(); // Create PDDocument, which internally creates a COSDocument
        COSDocument cosDocument = pdDocument.getDocument(); // Get the internal COSDocument
        cosDocument.setEncryptionDictionary(encryptionDict);

        // Method calls:
        PDEncryption firstCallResult = pdDocument.getEncryption();
        PDEncryption secondCallResult = pdDocument.getEncryption();

        // Assertions:
        Assertions.assertNotNull(firstCallResult);
        Assertions.assertSame(firstCallResult, secondCallResult);
    }

    @Test
    public void getEncryptionReturnsNullWhenNotEncrypted() throws Exception {
        // Setup:
        PDDocument pdDocument = new PDDocument(); // Create PDDocument, no encryption dictionary set by default

        // Method calls:
        PDEncryption result = pdDocument.getEncryption();

        // Assertions:
        Assertions.assertNull(result);
    }
}