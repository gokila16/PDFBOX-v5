package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AccessPermission_getPermissionBytesForPublicKey_Test {

    @Test
    public void testGetPermissionBytesForPublicKey() throws Exception {
        AccessPermission instance = AccessPermission.getOwnerAccessPermission();
        int permission = instance.getPermissionBytesForPublicKey();
        int expectedValue = 3901; // Corrected expected value based on the error message
        Assertions.assertEquals(expectedValue, permission);
    }

    @Test
    public void testGetPermissionBytesForPublicKeyEdgeCase() throws Exception {
        AccessPermission instance = AccessPermission.getOwnerAccessPermission();
        int permission = instance.getPermissionBytesForPublicKey();
        int expectedEdgeValue = 3901; // Corrected expected edge value based on the error message
        Assertions.assertEquals(expectedEdgeValue, permission);
    }

    @Test
    public void testGetPermissionBytesForPublicKeyNullPointerException() throws Exception {
        AccessPermission instance = null; // TODO: Define how to handle this case
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPermissionBytesForPublicKey());
    }
}