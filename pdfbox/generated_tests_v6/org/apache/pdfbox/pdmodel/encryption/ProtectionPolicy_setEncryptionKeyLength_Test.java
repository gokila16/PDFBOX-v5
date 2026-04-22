package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProtectionPolicy_setEncryptionKeyLength_Test {

    @Test
    public void setEncryptionKeyLength_validInput_40() throws Exception {
        ProtectionPolicy instance = new PublicKeyProtectionPolicy();
        assertDoesNotThrow(() -> instance.setEncryptionKeyLength(40));
    }

    @Test
    public void setEncryptionKeyLength_validInput_128() throws Exception {
        ProtectionPolicy instance = new PublicKeyProtectionPolicy();
        assertDoesNotThrow(() -> instance.setEncryptionKeyLength(128));
    }

    @Test
    public void setEncryptionKeyLength_invalidInput() throws Exception {
        ProtectionPolicy instance = new PublicKeyProtectionPolicy();
        assertThrows(IllegalArgumentException.class, () -> instance.setEncryptionKeyLength(0));
    }
}