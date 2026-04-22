package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.security.Provider;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SecurityProvider_getProvider_Test {

    @Test
    @Order(1)
    void getProviderReturnsBouncyCastleProviderOnFirstCall() throws IOException {
        // Setup: none

        // Method calls:
        java.security.Provider actualProvider = SecurityProvider.getProvider();

        // Assertions:
        Assertions.assertNotNull(actualProvider);
        Assertions.assertInstanceOf(org.bouncycastle.jce.provider.BouncyCastleProvider.class, actualProvider);
    }

    @Test
    @Order(2)
    void getProviderReturnsSameInstanceOnSubsequentCalls() throws IOException {
        // Setup:
        java.security.Provider firstProvider = SecurityProvider.getProvider();

        // Method calls:
        java.security.Provider secondProvider = SecurityProvider.getProvider();

        // Assertions:
        Assertions.assertNotNull(secondProvider);
        Assertions.assertSame(firstProvider, secondProvider);
    }
}