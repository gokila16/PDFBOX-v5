package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AccessPermission_isOwnerPermission_Test {

    @Test
    public void testIsOwnerPermissionHappyPath() throws Exception {
        AccessPermission instance = AccessPermission.getOwnerAccessPermission();
        boolean canAssemble = instance.canAssembleDocument();
        boolean canExtract = instance.canExtractContent();
        boolean canExtractAccessibility = instance.canExtractForAccessibility();
        boolean canFillIn = instance.canFillInForm();
        boolean canModify = instance.canModify();
        boolean canModifyAnnotations = instance.canModifyAnnotations();
        boolean canPrint = instance.canPrint();
        boolean canPrintFaithful = instance.canPrintFaithful();
        boolean result = instance.isOwnerPermission();
        Assertions.assertTrue(result);
    }

    @Test
    public void testIsOwnerPermissionEdgeCase() throws Exception {
        AccessPermission instance = AccessPermission.getOwnerAccessPermission();
        boolean canAssemble = instance.canAssembleDocument();
        boolean canExtract = instance.canExtractContent();
        boolean canExtractAccessibility = instance.canExtractForAccessibility();
        boolean canFillIn = instance.canFillInForm();
        boolean canModify = instance.canModify();
        boolean canModifyAnnotations = instance.canModifyAnnotations();
        boolean canPrint = instance.canPrint();
        boolean canPrintFaithful = instance.canPrintFaithful();
        boolean result = instance.isOwnerPermission();
        Assertions.assertFalse(result);
    }

    @Test
    public void testIsOwnerPermissionNullPointerException() throws Exception {
        AccessPermission instance = null; // TODO: Define how to handle null case
        Assertions.assertThrows(NullPointerException.class, () -> instance.isOwnerPermission());
    }
}