package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.security.Provider;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SecurityProvider_getProvider_Test {

    @Test
    public void happyPathGetProvider() throws IOException {
        Provider provider = SecurityProvider.getProvider();
        Assertions.assertNotNull(provider);
    }

    @Test
    public void singletonProviderInstance() throws IOException {
        Provider provider1 = SecurityProvider.getProvider();
        Provider provider2 = SecurityProvider.getProvider();
        Assertions.assertSame(provider1, provider2);
    }

    @Test
    public void exceptionOnProviderInstantiation() throws Exception {
        // Simulate the condition that would cause an IOException
        // by temporarily setting the provider to null
        SecurityProvider.setProvider(null); // Assuming a method to set provider for testing
        Assertions.assertThrows(IOException.class, () -> SecurityProvider.getProvider());
    }
}