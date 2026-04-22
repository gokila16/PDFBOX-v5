package org.apache.pdfbox.pdmodel.encryption;

import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PublicKeyDecryptionMaterial_getPrivateKey_Test {

    @Test
    public void happyPathGetPrivateKey() throws KeyStoreException {
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial((KeyStore) null, "test", "test");
        KeyStore keyStore = instance.getKeyStore(); // Corrected line
        Enumeration<String> aliases = keyStore.aliases();
        String keyStoreAlias = aliases.nextElement();
        Key privateKey = instance.getPrivateKey();
        Assertions.assertNotNull(privateKey);
    }

    @Test
    public void edgeCaseMultipleKeys() throws KeyStoreException {
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial((KeyStore) null, "test", "test");
        Assertions.assertThrows(KeyStoreException.class, () -> instance.getPrivateKey());
    }

    @Test
    public void expectedExceptionUnrecoverableKey() throws KeyStoreException {
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial((KeyStore) null, "test", "test");
        Assertions.assertThrows(KeyStoreException.class, () -> instance.getPrivateKey());
    }
}