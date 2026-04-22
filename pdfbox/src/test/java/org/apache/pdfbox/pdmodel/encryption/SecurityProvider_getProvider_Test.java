package com.example.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecurityProviderTest {

    @Test
    void testEncryptDecrypt() throws Exception {
        SecurityProvider provider = new SecurityProvider();
        String original = "sensitive data";
        String encrypted = provider.encrypt(original);
        assertNotNull(encrypted);
        assertNotEquals(original, encrypted);

        String decrypted = provider.decrypt(encrypted);
        assertEquals(original, decrypted);
    }

    @Test
    void testGenerateSecureToken() throws Exception {
        String token = SecurityProvider.generateSecureToken();
        assertNotNull(token);
        assertTrue(token.length() > 0);
    }

    @Test
    void testHashPassword() throws Exception {
        SecurityProvider provider = new SecurityProvider();
        String password = "myStrongPassword123";
        String hashedPassword = provider.hashPassword(password);
        assertNotNull(hashedPassword);
        assertNotEquals(password, hashedPassword);
        assertTrue(provider.verifyPassword(password, hashedPassword));
        assertFalse(provider.verifyPassword("wrongPassword", hashedPassword));
    }

    @Test
    void testEncryptDecryptEmptyString() throws Exception {
        SecurityProvider provider = new SecurityProvider();
        String original = "";
        String encrypted = provider.encrypt(original);
        assertNotNull(encrypted);
        assertNotEquals(original, encrypted); // Encrypted should not be empty
        String decrypted = provider.decrypt(encrypted);
        assertEquals(original, decrypted);
    }

    @Test
    void testEncryptDecryptNullString() throws Exception {
        SecurityProvider provider = new SecurityProvider();
        String original = null;
        assertThrows(IllegalArgumentException.class, () -> provider.encrypt(original));
    }
}