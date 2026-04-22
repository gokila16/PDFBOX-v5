package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.PDEncryption;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class StandardSecurityHandler_prepareForDecryption_Test {

    @Test
    public void happyPathPrepareForDecryption() throws IOException {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        PDEncryption encryption = new PDEncryption();
        COSArray documentIDArray = new COSArray();
        DecryptionMaterial decryptionMaterial = new StandardDecryptionMaterial("");
        
        Assertions.assertDoesNotThrow(() -> instance.prepareForDecryption(encryption, documentIDArray, decryptionMaterial));
    }

    @Test
    public void invalidDecryptionMaterial() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        PDEncryption encryption = new PDEncryption();
        COSArray documentIDArray = new COSArray();
        DecryptionMaterial decryptionMaterial = new DecryptionMaterial() {}; // Using an anonymous subclass
        
        Assertions.assertThrows(IOException.class, () -> instance.prepareForDecryption(encryption, documentIDArray, decryptionMaterial));
    }

    @Test
    public void invalidPasswordException() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        PDEncryption encryption = new PDEncryption();
        COSArray documentIDArray = new COSArray();
        DecryptionMaterial decryptionMaterial = new StandardDecryptionMaterial("wrongPassword");
        
        Assertions.assertThrows(InvalidPasswordException.class, () -> instance.prepareForDecryption(encryption, documentIDArray, decryptionMaterial));
    }
}