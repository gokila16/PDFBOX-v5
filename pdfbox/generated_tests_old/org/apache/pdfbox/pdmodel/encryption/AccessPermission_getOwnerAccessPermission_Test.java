package org.apache.pdfbox.pdmodel.encryption;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class AccessPermission_getOwnerAccessPermission_Test {

    @Test
    public void testGetOwnerAccessPermission() {
        // Arrange
        AccessPermission accessPermission = AccessPermission.getOwnerAccessPermission();

        // Act & Assert
        assertTrue(accessPermission.canAssembleDocument(), "Owner should be able to assemble the document");
        assertTrue(accessPermission.canExtractContent(), "Owner should be able to extract content");
        assertTrue(accessPermission.canExtractForAccessibility(), "Owner should be able to extract for accessibility");
        assertTrue(accessPermission.canFillInForm(), "Owner should be able to fill in forms");
        assertTrue(accessPermission.canModify(), "Owner should be able to modify the document");
        assertTrue(accessPermission.canModifyAnnotations(), "Owner should be able to modify annotations");
        assertTrue(accessPermission.canPrint(), "Owner should be able to print the document");
        assertTrue(accessPermission.canPrintFaithful(), "Owner should be able to print faithfully");
    }
}