package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_getSecurityHandler_Test {

    @Test
    public void happyPathGetSecurityHandler() throws IOException {
        PDEncryption instance = new PDEncryption();
        instance.setSecurityHandler((SecurityHandler<ProtectionPolicy>) null); // Set a valid security handler here
        SecurityHandler<ProtectionPolicy> securityHandler = instance.getSecurityHandler();
        Assertions.assertNotNull(securityHandler);
    }

    @Test
    public void exceptionWhenNoSecurityHandler() throws IOException {
        PDEncryption instance = new PDEncryption();
        instance.setSecurityHandler((SecurityHandler<ProtectionPolicy>) null); // Assuming a method to set the security handler to null
        Assertions.assertThrows(IOException.class, () -> instance.getSecurityHandler());
    }

    @Test
    public void nullSecurityHandler() throws IOException {
        PDEncryption instance = new PDEncryption();
        instance.setSecurityHandler((SecurityHandler<ProtectionPolicy>) null); // Assuming a method to set the security handler to null
        Assertions.assertThrows(IOException.class, () -> instance.getSecurityHandler());
    }
}