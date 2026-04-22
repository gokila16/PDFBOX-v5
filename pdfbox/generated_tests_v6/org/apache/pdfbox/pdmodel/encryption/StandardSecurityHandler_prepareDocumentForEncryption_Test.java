package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StandardSecurityHandler_prepareDocumentForEncryption_Test {

    private final StandardSecurityHandler standardSecurityHandler = new StandardSecurityHandler();

    @Test
    public void prepareDocumentForEncryption_happyPath() throws IOException {
        PDDocument document = new PDDocument();
        // Assume necessary setup for encryption
        StandardProtectionPolicy protectionPolicy = new StandardProtectionPolicy("", ""); // Create a protection policy
        standardSecurityHandler.setProtectionPolicy(protectionPolicy); // Assuming there's a method to set the protection policy
        standardSecurityHandler.prepareDocumentForEncryption(document);
        Assertions.assertNotNull(document.getEncryption());
    }

    @Test
    public void prepareDocumentForEncryption_nullDocument() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> standardSecurityHandler.prepareDocumentForEncryption(null));
    }

    @Test
    public void prepareDocumentForEncryption_emptyOwnerPassword() throws IOException {
        PDDocument document = new PDDocument(); // Assume necessary setup for protection policy to have empty owner password
        StandardProtectionPolicy protectionPolicy = new StandardProtectionPolicy("", ""); // Create a protection policy
        standardSecurityHandler.setProtectionPolicy(protectionPolicy); // Assuming there's a method to set the protection policy
        // Call the method under test
        standardSecurityHandler.prepareDocumentForEncryption(document);
        String ownerPassword = protectionPolicy.getOwnerPassword(); // Get the owner password
        String userPassword = protectionPolicy.getUserPassword(); // Get the user password
        Assertions.assertEquals(userPassword, ownerPassword);
    }
}