package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AccessPermission_getOwnerAccessPermission_Test {

    @Test
    public void testGetOwnerAccessPermission() throws Exception {
        AccessPermission ret = AccessPermission.getOwnerAccessPermission();
        Assertions.assertNotNull(ret);
        Assertions.assertTrue(ret.canAssembleDocument());
        Assertions.assertTrue(ret.canExtractContent());
        Assertions.assertTrue(ret.canExtractForAccessibility());
        Assertions.assertTrue(ret.canFillInForm());
        Assertions.assertTrue(ret.canModify());
        Assertions.assertTrue(ret.canModifyAnnotations());
        Assertions.assertTrue(ret.canPrint());
        Assertions.assertTrue(ret.canPrintFaithful());
    }

    @Test
    public void testGetOwnerAccessPermissionDefaultValues() throws Exception {
        AccessPermission ret = AccessPermission.getOwnerAccessPermission();
        Assertions.assertTrue(ret.canAssembleDocument());
        Assertions.assertTrue(ret.canExtractContent());
        Assertions.assertTrue(ret.canExtractForAccessibility());
        Assertions.assertTrue(ret.canFillInForm());
        Assertions.assertTrue(ret.canModify());
        Assertions.assertTrue(ret.canModifyAnnotations());
        Assertions.assertTrue(ret.canPrint());
        Assertions.assertTrue(ret.canPrintFaithful());
    }

    @Test
    public void testGetOwnerAccessPermissionNull() throws Exception {
        AccessPermission ret = AccessPermission.getOwnerAccessPermission();
        Assertions.assertNotNull(ret);
    }
}