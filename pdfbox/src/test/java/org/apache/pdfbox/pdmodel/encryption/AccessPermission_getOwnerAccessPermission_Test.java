package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;

public class AccessPermission_getOwnerAccessPermission_Test {

    @Test
    public void getOwnerAccessPermission_returnsCorrectPermissions() throws Exception {
        // Method calls
        AccessPermission ownerPermissions = AccessPermission.getOwnerAccessPermission();

        // Assertions
        Assertions.assertNotNull(ownerPermissions);
        Assertions.assertTrue(ownerPermissions.canAssembleDocument());
        Assertions.assertTrue(ownerPermissions.canExtractContent());
        Assertions.assertTrue(ownerPermissions.canExtractForAccessibility());
        Assertions.assertTrue(ownerPermissions.canFillInForm());
        Assertions.assertTrue(ownerPermissions.canModify());
        Assertions.assertTrue(ownerPermissions.canModifyAnnotations());
        Assertions.assertTrue(ownerPermissions.canPrint());
        Assertions.assertTrue(ownerPermissions.canPrintFaithful());
    }
}