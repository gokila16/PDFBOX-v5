package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

public class ProtectionPolicy_setEncryptionKeyLength_Test {

    @Test
    public void testSetEncryptionKeyLength_invalidKeyLengthThrowsException() throws Exception {
        // Setup:
        ProtectionPolicy instance = new PublicKeyProtectionPolicy();
        int l = 0;

        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setEncryptionKeyLength(l));
        // Assertions:
        // assertThrows(IllegalArgumentException.class) confirms the exception type.
    }

    @Test
    public void testSetEncryptionKeyLength_validKeyLength40SetsField() throws Exception {
        // Setup:
        ProtectionPolicy instance = new PublicKeyProtectionPolicy();
        int l = 40;

        // Method calls:
        instance.setEncryptionKeyLength(l);
        int actualLength = instance.getEncryptionKeyLength();

        // Assertions:
        Assertions.assertEquals(40, actualLength);
    }

    @Test
    public void testSetEncryptionKeyLength_validKeyLength128SetsField() throws Exception {
        // Setup:
        ProtectionPolicy instance = new PublicKeyProtectionPolicy();
        int l = 128;

        // Method calls:
        instance.setEncryptionKeyLength(l);
        int actualLength = instance.getEncryptionKeyLength();

        // Assertions:
        Assertions.assertEquals(128, actualLength);
    }

    @Test
    public void testSetEncryptionKeyLength_validKeyLength256SetsField() throws Exception {
        // Setup:
        ProtectionPolicy instance = new PublicKeyProtectionPolicy();
        int l = 256;

        // Method calls:
        instance.setEncryptionKeyLength(l);
        int actualLength = instance.getEncryptionKeyLength();

        // Assertions:
        Assertions.assertEquals(256, actualLength);
    }
}