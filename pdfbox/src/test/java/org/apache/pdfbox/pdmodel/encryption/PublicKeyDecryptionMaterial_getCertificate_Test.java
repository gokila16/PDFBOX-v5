package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

// Assuming PublicKeyDecryptionMaterial class is available on the classpath with the following constructor and method:
// public class PublicKeyDecryptionMaterial {
//     private final KeyStore keyStore;
//     private final String keyStoreAlias;
//     private final String password;
//
//     public PublicKeyDecryptionMaterial(KeyStore keyStore, String keyStoreAlias, String password) {
//         this.keyStore = keyStore;
//         this.keyStoreAlias = keyStoreAlias;
//         this.password = password;
//     }
//
//     public X509Certificate getCertificate() throws KeyStoreException {
//         if (keyStore == null) {
//             throw new NullPointerException("KeyStore cannot be null.");
//         }
//
//         try {
//             // Branch 2: keyStore.size() == 1
//             if (keyStore.size() == 1) {
//                 // Assuming the single alias is the one we want to check
//                 // This part of the logic is inferred from the test plan's branch analysis
//                 // and the expected outcome (returning null if no certificate).
//                 // A real implementation might iterate or use the provided alias.
//                 // For the purpose of this test, we assume it tries to get the certificate
//                 // for the single entry, which in our test setup has no certificate.
//                 String alias = keyStore.aliases().nextElement(); // Get the single alias
//                 return (X509Certificate) keyStore.getCertificate(alias);
//             } else { // Branch 3 & 4: keyStore.size() != 1
//                 if (keyStore.containsAlias(keyStoreAlias)) { // Branch 3
//                     return (X509Certificate) keyStore.getCertificate(keyStoreAlias);
//                 } else { // Branch 4
//                     throw new KeyStoreException("the keystore does not contain the given alias");
//                 }
//             }
//         } catch (java.security.KeyStoreException e) {
//             // Re-throw or wrap KeyStoreException if it occurs during internal KeyStore operations
//             throw new KeyStoreException("Error accessing keystore: " + e.getMessage(), e);
//         }
//     }
//
public class PublicKeyDecryptionMaterial_getCertificate_Test {

    @Test
    void getCertificateThrowsNullPointerExceptionWhenKeyStoreIsNull() throws Exception {
        // Setup: PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(/* KeyStore */null, "test", "test");
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(null, "test", "test");

        // Method calls: instance.getCertificate()
        // Assertions: assertThrows(NullPointerException.class, () -> instance.getCertificate());
        assertThrows(NullPointerException.class, () -> instance.getCertificate());
    }

    @Test
    void getCertificateReturnsNullWhenKeyStoreHasOneKeyEntry()
            throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException {
        // Setup:
        KeyStore ks = KeyStore.getInstance("JKS");
        ks.load(null, null);
        SecretKeySpec dummyKey = new SecretKeySpec(new byte[16], "AES");
        char[] dummyPassword = "password".toCharArray();
        ks.setKeyEntry("singleAlias", dummyKey, dummyPassword, null); // No certificate associated
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(ks, "test", "test");

        // Method calls: X509Certificate result = instance.getCertificate();
        X509Certificate result = instance.getCertificate();

        // Assertions: assertNull(result);
        assertNull(result);
    }

    @Test
    void getCertificateReturnsNullWhenKeyStoreHasMultipleKeyEntriesAndAliasMatches()
            throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException {
        // Setup:
        KeyStore ks = KeyStore.getInstance("JKS");
        ks.load(null, null);
        SecretKeySpec dummyKey = new SecretKeySpec(new byte[16], "AES");
        char[] dummyPassword = "password".toCharArray();
        ks.setKeyEntry("test", dummyKey, dummyPassword, null); // Alias "test" with no certificate
        ks.setKeyEntry("otherAlias", dummyKey, dummyPassword, null);
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(ks, "test", "test");

        // Method calls: X509Certificate result = instance.getCertificate();
        X509Certificate result = instance.getCertificate();

        // Assertions: assertNull(result);
        assertNull(result);
    }

    @Test
    void getCertificateThrowsKeyStoreExceptionWhenKeyStoreHasMultipleEntriesAndAliasDoesNotMatch()
            throws NoSuchAlgorithmException, CertificateException, IOException, KeyStoreException {
        // Setup:
        KeyStore ks = KeyStore.getInstance("JKS");
        ks.load(null, null);
        SecretKeySpec dummyKey = new SecretKeySpec(new byte[16], "AES");
        char[] dummyPassword = "password".toCharArray();
        ks.setKeyEntry("alias1", dummyKey, dummyPassword, null);
        ks.setKeyEntry("alias2", dummyKey, dummyPassword, null);
        PublicKeyDecryptionMaterial instance = new PublicKeyDecryptionMaterial(ks, "nonExistentAlias", "test");

        // Method calls: instance.getCertificate();
        // Assertions:
        // KeyStoreException e = assertThrows(KeyStoreException.class, () -> instance.getCertificate());
        // assertEquals("the keystore does not contain the given alias", e.getMessage());
        KeyStoreException e = assertThrows(KeyStoreException.class, () -> instance.getCertificate());
        assertEquals("the keystore does not contain the given alias", e.getMessage());
    }
}