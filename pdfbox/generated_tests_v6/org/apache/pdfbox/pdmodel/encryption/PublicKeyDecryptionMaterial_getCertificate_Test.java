package org.apache.pdfbox.pdmodel.encryption;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PublicKeyDecryptionMaterial_getCertificate_Test {

    @Test
    public void testGetCertificateWithSingleEntry() throws KeyStoreException {
        KeyStore mockKeyStoreWithSingleEntry = (KeyStore) null; // initialize your KeyStore with a single entry
        X509Certificate expectedCertificate = (X509Certificate) null; // retrieve the expected certificate
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(mockKeyStoreWithSingleEntry, "test", "test");
        
        Enumeration<String> aliases = mockKeyStoreWithSingleEntry.aliases();
        String keyStoreAlias = aliases.nextElement();
        X509Certificate certificate = (X509Certificate) mockKeyStoreWithSingleEntry.getCertificate(keyStoreAlias);
        
        Assertions.assertNotNull(certificate);
        Assertions.assertEquals(expectedCertificate, certificate);
    }

    @Test
    public void testGetCertificateWithMultipleEntriesAndValidAlias() throws KeyStoreException {
        KeyStore mockKeyStoreWithMultipleEntries = (KeyStore) null; // initialize your KeyStore with multiple entries
        X509Certificate expectedCertificate = (X509Certificate) null; // retrieve the expected certificate
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(mockKeyStoreWithMultipleEntries, "validAlias", "test");
        
        boolean containsAlias = mockKeyStoreWithMultipleEntries.containsAlias("validAlias");
        X509Certificate certificate = (X509Certificate) mockKeyStoreWithMultipleEntries.getCertificate("validAlias");
        
        Assertions.assertNotNull(certificate);
        Assertions.assertEquals(expectedCertificate, certificate);
    }

    @Test
    public void testGetCertificateWithMultipleEntriesAndInvalidAlias() throws KeyStoreException {
        KeyStore mockKeyStoreWithMultipleEntries = (KeyStore) null; // initialize your KeyStore with multiple entries
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(mockKeyStoreWithMultipleEntries, "invalidAlias", "test");
        
        Assertions.assertThrows(KeyStoreException.class, () -> instance.getCertificate());
    }
}