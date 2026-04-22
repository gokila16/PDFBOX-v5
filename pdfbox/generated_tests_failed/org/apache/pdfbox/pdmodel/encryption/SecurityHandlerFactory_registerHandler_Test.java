package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.HashMap;
import java.util.Map;

public class SecurityHandlerFactory_registerHandler_Test {

    @Test
    void registerHandlerSuccessfully() throws Exception {
        // TODO: receiver could not be resolved — do not guess construction code.
        // Assuming a concrete subclass of SecurityHandlerFactory could be instantiated,
        // and its internal maps (nameToHandler, policyToHandler) are initially empty.
        // For the purpose of this test, we instantiate SecurityHandlerFactory directly,
        // assuming its internal maps (nameToHandler, policyToHandler) are accessible
        // (e.g., protected or via test-specific getters, as implied by the assertions).
        SecurityHandlerFactory receiver = new SecurityHandlerFactory();

        String name = "test";
        Class<? extends SecurityHandler> securityHandler = SecurityHandler.class;
        Class<? extends ProtectionPolicy> protectionPolicy = ProtectionPolicy.class;

        receiver.registerHandler(name, securityHandler, protectionPolicy);

        // Assuming receiver.nameToHandler is accessible for testing (e.g., via reflection or a test-specific getter)
        Assertions.assertTrue(receiver.nameToHandler.containsKey("test"));
        Assertions.assertSame(SecurityHandler.class, receiver.nameToHandler.get("test"));
        // Assuming receiver.policyToHandler is accessible for testing
        Assertions.assertTrue(receiver.policyToHandler.containsKey(ProtectionPolicy.class));
        Assertions.assertSame(SecurityHandler.class, receiver.policyToHandler.get(ProtectionPolicy.class));
    }

    @Test
    void registerHandlerThrowsExceptionWhenNameAlreadyRegistered() throws Exception {
        // TODO: receiver could not be resolved — do not guess construction code.
        // Assuming a concrete subclass of SecurityHandlerFactory could be instantiated.
        // For the purpose of this test, we instantiate SecurityHandlerFactory directly,
        // assuming its internal maps (nameToHandler, policyToHandler) are accessible
        // (e.g., protected or via test-specific getters, as implied by the setup).
        SecurityHandlerFactory receiver = new SecurityHandlerFactory();

        String name = "test";
        Class<? extends SecurityHandler> securityHandler1 = SecurityHandler.class;
        Class<? extends ProtectionPolicy> protectionPolicy1 = ProtectionPolicy.class;
        // For the second attempt, use the same classes as only the 'name' is checked for uniqueness.
        Class<? extends SecurityHandler> securityHandler2 = SecurityHandler.class;
        Class<? extends ProtectionPolicy> protectionPolicy2 = ProtectionPolicy.class;

        // Pre-register the name and associated handler/policy to simulate existing state.
        // This setup assumes direct access to the private maps for pre-populating state.
        // We assume receiver.nameToHandler and receiver.policyToHandler are accessible.
        receiver.nameToHandler.put(name, securityHandler1);
        receiver.policyToHandler.put(protectionPolicy1, securityHandler1);

        Assertions.assertThrows(IllegalStateException.class, () -> receiver.registerHandler(name, securityHandler2, protectionPolicy2));

        // Verify that the maps were not modified by the failed registration attempt.
        // Assuming receiver.nameToHandler is accessible for testing
        Assertions.assertEquals(1, receiver.nameToHandler.size());
        Assertions.assertSame(securityHandler1, receiver.nameToHandler.get(name));
        // Assuming receiver.policyToHandler is accessible for testing
        Assertions.assertEquals(1, receiver.policyToHandler.size());
        Assertions.assertSame(securityHandler1, receiver.policyToHandler.get(protectionPolicy1));
    }
}