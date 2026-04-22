package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import org.apache.pdfbox.pdmodel.encryption.ProtectionPolicy;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_getEncryption_Test {

    @Test
    public void happyPathGetEncryption() throws Exception {
        // Setup: Create a mock document that is encrypted.
        PDDocument document = new PDDocument(new COSDocument());
        PDEncryption encryption = new PDEncryption(document.getEncryptionDictionary());
        
        // Method calls: 
        PDEncryption result = document.getEncryption();
        
        // Assertions: 
        Assertions.assertNotNull(result);
        Assertions.assertEquals(encryption, result);
    }

    @Test
    public void edgeCaseGetEncryptionWhenNotEncrypted() throws Exception {
        // Setup: Create a mock document that is not encrypted.
        PDDocument document = new PDDocument(new COSDocument());
        
        // Method calls: 
        PDEncryption result = document.getEncryption();
        
        // Assertions: 
        Assertions.assertNull(result);
    }

    @Test
    public void expectedExceptionGetEncryptionWhenSecurityHandlerNull() throws IOException {
        // Setup: Create a mock document that is encrypted but does not have a security handler.
        PDDocument document = new PDDocument(new COSDocument());
        PDEncryption result = document.getEncryption();
        
        // Assertions: 
        Assertions.assertThrows(IOException.class, () -> result.getSecurityHandler().setSecurityHandler((SecurityHandler<ProtectionPolicy>) null));
    }
}