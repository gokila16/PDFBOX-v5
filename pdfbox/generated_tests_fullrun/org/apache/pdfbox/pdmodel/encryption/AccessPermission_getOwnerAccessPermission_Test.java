package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccessPermission_getOwnerAccessPermission_Test {

    @Test
    public void getOwnerAccessPermissionReturnsCorrectlyConfiguredObject() throws Exception {
        // Method calls:
        AccessPermission accessPermission = AccessPermission.getOwnerAccessPermission();

        // Assertions:
        assertNotNull(accessPermission);
        assertTrue(accessPermission.canAssembleDocument());
        assertTrue(accessPermission.canExtractContent());
        assertTrue(accessPermission.canExtractForAccessibility());
        assertTrue(accessPermission.canFillInForm());
        assertTrue(accessPermission.canModify());
        assertTrue(accessPermission.canModifyAnnotations());
        assertTrue(accessPermission.canPrint());
        assertTrue(accessPermission.canPrintFaithful());
    }
}