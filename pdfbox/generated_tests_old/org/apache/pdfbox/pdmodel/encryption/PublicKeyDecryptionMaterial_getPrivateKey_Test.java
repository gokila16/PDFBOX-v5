package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Enumeration;

import static org.junit.jupiter.api.Assertions.*;

class PublicKeyDecryptionMaterial_getPrivateKey_Test {

    private KeyStore keyStore;
    private PublicKeyDecryptionMaterial publicKeyDecryptionMaterial;
    private String alias;
    private String password;
    private PrivateKey privateKey;

    @BeforeEach
    void setUp() throws Exception {
        // Initialize the KeyStore and PublicKeyDecryptionMaterial
        keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null); // Load an empty keystore for testing

        // Create a dummy key pair for testing
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        KeyPair keyPair = keyPairGenerator.generateKeyPair();
        privateKey = keyPair.getPrivate();

        // Create a dummy certificate for the key
        Certificate[] chain = new Certificate[1];
        chain[0] = generateDummyCertificate(keyPair);

        // Set the key entry in the keystore
        password = "testPassword";
        alias = "testAlias";
        keyStore.setKeyEntry(alias, privateKey, password.toCharArray(), chain);

        publicKeyDecryptionMaterial = new PublicKeyDecryptionMaterial(keyStore, alias, password);
    }

    private X509Certificate generateDummyCertificate(KeyPair keyPair) throws CertificateException {
        // This method should generate a dummy X509 certificate for the key pair
        // For simplicity, we can return null or a mock certificate
        // In a real scenario, you would use a library to create a valid certificate
        return null; // Replace with actual certificate generation logic if needed
    }

    @Test
    void testGetPrivateKey_withSingleEntry_returnsPrivateKey() throws KeyStoreException, NoSuchAlgorithmException, UnrecoverableKeyException {
        // Arrange: Ensure the keystore has only one entry
        Enumeration<String> aliases = keyStore.aliases();
        assertTrue(aliases.hasMoreElements(), "Keystore should have at least one alias");

        // Act: Call the method under test
        Key retrievedPrivateKey = publicKeyDecryptionMaterial.getPrivateKey();

        // Assert: Verify that the returned key is not null and matches the expected key
        assertNotNull(retrievedPrivateKey, "The private key should not be null");
        assertEquals(privateKey, retrievedPrivateKey, "The returned private key should match the expected key");
    }

    @Test
    void testGetPrivateKey_withMultipleEntries_throwsKeyStoreException() throws Exception {
        // Arrange: Add another entry to the keystore
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        KeyPair anotherKeyPair = keyPairGenerator.generateKeyPair();
        Certificate[] anotherChain = new Certificate[1];
        anotherChain[0] = generateDummyCertificate(anotherKeyPair);
        
        keyStore.setKeyEntry("anotherAlias", anotherKeyPair.getPrivate(), password.toCharArray(), anotherChain);

        // Act & Assert: Call the method and expect a KeyStoreException
        KeyStoreException exception = assertThrows(KeyStoreException.class, () -> {
            publicKeyDecryptionMaterial.getPrivateKey();
        });

        // Assert: Verify the exception message
        assertEquals("the keystore does not contain the given alias", exception.getMessage());
    }
}