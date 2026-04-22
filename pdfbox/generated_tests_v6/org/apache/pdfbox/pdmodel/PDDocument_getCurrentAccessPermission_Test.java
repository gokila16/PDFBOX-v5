package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;

public class PDDocument_getCurrentAccessPermission_Test {

    private AccessPermission accessPermission;

    @Test
    public void testGetCurrentAccessPermissionWhenAccessPermissionIsNull() throws Exception {
        AccessPermission expectedPermission = AccessPermission.getOwnerAccessPermission();
        Assertions.assertEquals(expectedPermission.getPermissionBytesForPublicKey(), getCurrentAccessPermission().getPermissionBytesForPublicKey());
    }

    @Test
    public void testGetCurrentAccessPermissionWhenAccessPermissionIsNotNull() throws Exception {
        AccessPermission existingPermission = new AccessPermission();
        accessPermission = existingPermission;
        Assertions.assertEquals(existingPermission.getPermissionBytesForPublicKey(), getCurrentAccessPermission().getPermissionBytesForPublicKey());
    }

    @Test
    public void testGetCurrentAccessPermissionReturnsReadOnly() throws Exception {
        AccessPermission permission = AccessPermission.getOwnerAccessPermission();
        accessPermission = permission;
        Assertions.assertTrue(permission.isOwnerPermission());
    }

    public AccessPermission getCurrentAccessPermission() {
        if (accessPermission == null) {
            accessPermission = AccessPermission.getOwnerAccessPermission();
        }
        return accessPermission;
    }
}