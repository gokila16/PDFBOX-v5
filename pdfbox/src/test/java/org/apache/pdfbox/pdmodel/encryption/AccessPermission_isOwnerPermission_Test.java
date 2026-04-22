package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AccessPermission_isOwnerPermission_Test {

    @Test
    public void isOwnerPermissionReturnsTrueForOwnerAccessPermission() throws Exception {
        // Setup: AccessPermission instance = AccessPermission.getOwnerAccessPermission();
        AccessPermission instance = AccessPermission.getOwnerAccessPermission();

        // Method calls: boolean result = instance.isOwnerPermission();
        boolean result = instance.isOwnerPermission();

        // Assertions: Assertions.assertTrue(result);
        Assertions.assertTrue(result);
    }
}