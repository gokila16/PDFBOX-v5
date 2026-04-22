package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;

public class AccessPermission_getPermissionBytesForPublicKey_Test {

    @Test
    void getPermissionBytesForPublicKeyReturnsCorrectValue() throws Exception {
        // Setup
        AccessPermission instance = AccessPermission.getOwnerAccessPermission();

        // Method calls
        int result = instance.getPermissionBytesForPublicKey();

        // Assertions
        // The method getPermissionBytesForPublicKey sets bit 1 to true,
        // and bits 7, 8, and 13-32 to false.
        // When starting with AccessPermission.getOwnerAccessPermission(),
        // bits 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 are initially set to 1.
        // After the method call:
        // Bit 1 becomes 1 (1 << 0 = 1)
        // Bits 3, 4, 5, 6 remain 1 (1 << 2 = 4, 1 << 3 = 8, 1 << 4 = 16, 1 << 5 = 32)
        // Bits 7, 8 become 0
        // Bits 9, 10, 11, 12 remain 1 (1 << 8 = 256, 1 << 9 = 512, 1 << 10 = 1024, 1 << 11 = 2048)
        // Bits 13-32 become 0 (they were already 0)
        // Sum = 1 + 4 + 8 + 16 + 32 + 256 + 512 + 1024 + 2048 = 3901
        assertEquals(3901, result);
    }
}