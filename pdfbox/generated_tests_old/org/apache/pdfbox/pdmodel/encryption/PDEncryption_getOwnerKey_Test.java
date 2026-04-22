package org.apache.pdfbox.pdmodel.encryption;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDEncryption_getOwnerKey_Test {

    private StandardProtectionPolicy protectionPolicy;

    @BeforeEach
    public void setUp() {
        // Assuming the constructor requires two strings and an AccessPermission object
        String ownerPassword = "ownerPassword";
        String userPassword = "userPassword";
        AccessPermission accessPermission = new AccessPermission();
        protectionPolicy = new StandardProtectionPolicy(ownerPassword, userPassword, accessPermission);
    }

    @Test
    public void testGetOwnerKey_NotNull() throws IOException {
        // Act
        byte[] actualOwnerKey = protectionPolicy.getOwnerKey();

        // Assert
        assertNotNull(actualOwnerKey, "The owner key should not be null.");
    }
}