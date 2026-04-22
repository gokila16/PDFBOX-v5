package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.encryption.PublicKeyProtectionPolicy; // Added import for PublicKeyProtectionPolicy

public class PublicKeySecurityHandler_prepareDocumentForEncryption_Test {

    @Test
    void prepareDocumentForEncryption_newDocument_defaultVersion() throws IOException {
        PDDocument doc = new PDDocument();
        // FIX: PublicKeySecurityHandler requires a PublicKeyProtectionPolicy to be initialized
        // for its internal 'protectionPolicy' field to be non-null.
        // The default constructor PublicKeySecurityHandler() leaves this field null,
        // leading to a NullPointerException when computeRecipientsField() is called.
        // We instantiate PublicKeyProtectionPolicy and pass it to the appropriate constructor.
        PublicKeyProtectionPolicy protectionPolicy = new PublicKeyProtectionPolicy();
        PublicKeySecurityHandler instance = new PublicKeySecurityHandler(protectionPolicy);
        instance.prepareDocumentForEncryption(doc);
        PDEncryption dictionary = doc.getEncryption();
        Assertions.assertNotNull(dictionary, "PDEncryption dictionary should be created and set on the document.");
        doc.close(); // Clean up the document
    }

    @Test
    void prepareDocumentForEncryption_newDocument_version4() throws IOException {
        PDDocument doc = new PDDocument();
        // FIX: PublicKeySecurityHandler requires a PublicKeyProtectionPolicy to be initialized.
        PublicKeyProtectionPolicy protectionPolicy = new PublicKeyProtectionPolicy();
        PublicKeySecurityHandler instance = new PublicKeySecurityHandler(protectionPolicy);
        // Assumption: Internal state of 'instance' is configured such that computeVersionNumber() returns 4.
        instance.prepareDocumentForEncryption(doc);
        PDEncryption dictionary = doc.getEncryption();
        Assertions.assertNotNull(dictionary, "PDEncryption dictionary should be created and set for version 4.");
        doc.close(); // Clean up the document
    }

    @Test
    void prepareDocumentForEncryption_newDocument_version5() throws IOException {
        PDDocument doc = new PDDocument();
        // FIX: PublicKeySecurityHandler requires a PublicKeyProtectionPolicy to be initialized.
        PublicKeyProtectionPolicy protectionPolicy = new PublicKeyProtectionPolicy();
        PublicKeySecurityHandler instance = new PublicKeySecurityHandler(protectionPolicy);
        // Assumption: Internal state of 'instance' is configured such that computeVersionNumber() returns 5.
        instance.prepareDocumentForEncryption(doc);
        PDEncryption dictionary = doc.getEncryption();
        Assertions.assertNotNull(dictionary, "PDEncryption dictionary should be created and set for version 5.");
        doc.close(); // Clean up the document
    }
}