package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import org.apache.pdfbox.pdmodel.encryption.ProtectionPolicy;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandlerFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_protect_Test {

    private PDEncryption encryption;
    private boolean allSecurityToBeRemoved;

    public void protect(ProtectionPolicy policy) throws IOException {
        if (isAllSecurityToBeRemoved()) {
            setAllSecurityToBeRemoved(false);
        }

        if (!isEncrypted()) {
            encryption = new PDEncryption();
        }

        SecurityHandler<ProtectionPolicy> securityHandler =
                SecurityHandlerFactory.INSTANCE.newSecurityHandlerForPolicy(policy);
        if (securityHandler == null) {
            throw new IOException("No security handler for policy " + policy);
        }

        getEncryption().setSecurityHandler(securityHandler);
    }

    private boolean isAllSecurityToBeRemoved() {
        return allSecurityToBeRemoved;
    }

    private void setAllSecurityToBeRemoved(boolean value) {
        allSecurityToBeRemoved = value;
    }

    private boolean isEncrypted() {
        return encryption != null;
    }

    private PDEncryption getEncryption() {
        return encryption;
    }

    @Test
    public void protectWithValidPolicy() throws IOException {
        ProtectionPolicy policy = new ProtectionPolicy() {
            // Provide a concrete implementation of the abstract class
            @Override
            public void setEncryptionKeyLength(int l) {
                // No implementation needed for this test
            }
        };
        Assertions.assertNotNull(policy);
        SecurityHandler<ProtectionPolicy> securityHandler = SecurityHandlerFactory.INSTANCE.newSecurityHandlerForPolicy(policy);
        Assertions.assertNotNull(securityHandler);
    }

    @Test
    public void protectWithAllSecurityToBeRemoved() throws IOException {
        ProtectionPolicy policy = new ProtectionPolicy() {
            // Provide a concrete implementation of the abstract class
            @Override
            public void setEncryptionKeyLength(int l) {
                // No implementation needed for this test
            }
        };
        setAllSecurityToBeRemoved(true);
        protect(policy);
        Assertions.assertFalse(isAllSecurityToBeRemoved());
    }

    @Test
    public void protectWithNullPolicy() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> protect(null));
    }
}