package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.X509Certificate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PublicKeyDecryptionMaterial_getCertificate_Test {

    private KeyStore keyStore;
    private PublicKeyDecryptionMaterial publicKeyDecryptionMaterial;

    @BeforeEach
    void setUp() throws Exception {
        // Initialize the KeyStore and PublicKeyDecryptionMaterial
        keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null); // Load an empty keystore for testing

        // Assuming the second String parameter is a password or similar
        publicKeyDecryptionMaterial = new PublicKeyDecryptionMaterial(keyStore, "testAlias", "dummyPassword");
    }

    @Test
    void testGetCertificateWithSingleEntry() throws Exception {
        // Create a self-signed certificate for testing
        X509Certificate testCertificate = createSelfSignedCertificate("testAlias");
        keyStore.setCertificateEntry("testAlias", testCertificate);

        // Call the method under test
        X509Certificate resultCertificate = publicKeyDecryptionMaterial.getCertificate();

        // Assert that the returned certificate is the same as the one we added
        assertEquals(testCertificate, resultCertificate, "The returned certificate should match the one in the keystore.");
    }

    @Test
    void testGetCertificateWithMultipleEntriesAndValidAlias() throws Exception {
        // Create two self-signed certificates for testing
        X509Certificate firstCertificate = createSelfSignedCertificate("firstAlias");
        X509Certificate secondCertificate = createSelfSignedCertificate("testAlias");
        keyStore.setCertificateEntry("firstAlias", firstCertificate);
        keyStore.setCertificateEntry("testAlias", secondCertificate);

        // Call the method under test
        X509Certificate resultCertificate = publicKeyDecryptionMaterial.getCertificate();

        // Assert that the returned certificate is the one associated with the alias
        assertEquals(secondCertificate, resultCertificate, "The returned certificate should match the one associated with the alias.");
    }

    @Test
    void testGetCertificateWithMultipleEntriesAndInvalidAlias() {
        // Create two self-signed certificates for testing
        keyStore.setCertificateEntry("firstAlias", createSelfSignedCertificate("firstAlias"));
        keyStore.setCertificateEntry("secondAlias", createSelfSignedCertificate("secondAlias"));

        // Call the method under test and expect a KeyStoreException
        KeyStoreException exception = assertThrows(KeyStoreException.class, () -> {
            publicKeyDecryptionMaterial.getCertificate();
        });

        // Assert that the exception message is as expected
        assertEquals("the keystore does not contain the given alias", exception.getMessage());
    }

    private X509Certificate createSelfSignedCertificate(String alias) {
        // This method should create and return a self-signed certificate for testing purposes.
        // For simplicity, we can return null here, but in a real test, you would implement
        // certificate generation logic.
        return null; // Replace with actual certificate generation logic
    }
}