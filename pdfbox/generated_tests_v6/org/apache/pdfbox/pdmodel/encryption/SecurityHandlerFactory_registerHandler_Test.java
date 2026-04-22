package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public class SecurityHandlerFactory_registerHandler_Test {

    private final Map<String, Class<? extends SecurityHandler>> nameToHandler = new HashMap<>();
    private final Map<Class<? extends ProtectionPolicy>, Class<? extends SecurityHandler>> policyToHandler = new HashMap<>();
    private final SecurityHandlerFactory receiver = new SecurityHandlerFactory(nameToHandler, policyToHandler);

    @Test
    public void registerHandler_happyPath() throws Exception {
        String name = "test";
        Class<? extends SecurityHandler> securityHandler = StandardSecurityHandler.class;
        Class<? extends ProtectionPolicy> protectionPolicy = StandardProtectionPolicy.class;

        receiver.registerHandler(name, securityHandler, protectionPolicy);
        Assertions.assertTrue(nameToHandler.containsKey(name), "Handler should be registered");
    }

    @Test
    public void registerHandler_alreadyRegisteredName() throws Exception {
        String name = "test";
        Class<? extends SecurityHandler> securityHandler = StandardSecurityHandler.class;
        Class<? extends ProtectionPolicy> protectionPolicy = StandardProtectionPolicy.class;

        receiver.registerHandler(name, securityHandler, protectionPolicy);
        Assertions.assertThrows(IllegalStateException.class, () -> receiver.registerHandler(name, securityHandler, protectionPolicy), "Expected exception not thrown");
    }

    @Test
    public void registerHandler_alreadyRegisteredPolicy() throws Exception {
        String name = "test";
        Class<? extends SecurityHandler> securityHandler = StandardSecurityHandler.class;
        Class<? extends ProtectionPolicy> protectionPolicy = StandardProtectionPolicy.class;

        receiver.registerHandler(name, securityHandler, protectionPolicy);
        Assertions.assertThrows(IllegalStateException.class, () -> receiver.registerHandler("anotherName", securityHandler, protectionPolicy), "Expected exception not thrown");
    }
}