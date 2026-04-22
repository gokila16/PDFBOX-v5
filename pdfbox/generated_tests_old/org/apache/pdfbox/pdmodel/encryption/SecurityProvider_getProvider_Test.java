package org.apache.pdfbox.pdmodel.encryption;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.security.Provider;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SecurityProvider_getProvider_Test {

    @Test
    public void testGetProvider_ReturnsBouncyCastleProvider() throws IOException {
        // Act
        Provider securityProvider = SecurityProvider.getProvider();

        // Assert
        assertNotNull(securityProvider, "The security provider should not be null.");
        assertTrue(securityProvider instanceof BouncyCastleProvider, 
                   "The security provider should be an instance of BouncyCastleProvider.");
    }
}