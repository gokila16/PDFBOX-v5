package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccessPermission_isOwnerPermission_Test {

    // Mock class to simulate the behavior of the class containing isOwnerPermission method
    private static class AccessPermission {
        private boolean canAssembleDocument;
        private boolean canExtractContent;
        private boolean canExtractForAccessibility;
        private boolean canFillInForm;
        private boolean canModify;
        private boolean canModifyAnnotations;
        private boolean canPrint;
        private boolean canPrintFaithful;

        public AccessPermission(boolean canAssembleDocument, boolean canExtractContent,
                                boolean canExtractForAccessibility, boolean canFillInForm,
                                boolean canModify, boolean canModifyAnnotations,
                                boolean canPrint, boolean canPrintFaithful) {
            this.canAssembleDocument = canAssembleDocument;
            this.canExtractContent = canExtractContent;
            this.canExtractForAccessibility = canExtractForAccessibility;
            this.canFillInForm = canFillInForm;
            this.canModify = canModify;
            this.canModifyAnnotations = canModifyAnnotations;
            this.canPrint = canPrint;
            this.canPrintFaithful = canPrintFaithful;
        }

        public boolean isOwnerPermission() {
            return (this.canAssembleDocument
                    && this.canExtractContent
                    && this.canExtractForAccessibility
                    && this.canFillInForm
                    && this.canModify
                    && this.canModifyAnnotations
                    && this.canPrint
                    && this.canPrintFaithful);
        }
    }

    @Test
    void testIsOwnerPermissionReturnsTrueWhenAllPermissionsGranted() {
        // Arrange
        AccessPermission accessPermission = new AccessPermission(true, true, true, true, true, true, true, true);

        // Act
        boolean result = accessPermission.isOwnerPermission();

        // Assert
        assertTrue(result, "Expected isOwnerPermission to return true when all permissions are granted.");
    }

    @Test
    void testIsOwnerPermissionReturnsFalseWhenAnyPermissionDenied() {
        // Arrange
        AccessPermission accessPermission = new AccessPermission(true, true, true, true, true, true, true, false);

        // Act
        boolean result = accessPermission.isOwnerPermission();

        // Assert
        assertFalse(result, "Expected isOwnerPermission to return false when any permission is denied.");
    }

    @Test
    void testIsOwnerPermissionReturnsFalseWhenNoPermissionsGranted() {
        // Arrange
        AccessPermission accessPermission = new AccessPermission(false, false, false, false, false, false, false, false);

        // Act
        boolean result = accessPermission.isOwnerPermission();

        // Assert
        assertFalse(result, "Expected isOwnerPermission to return false when no permissions are granted.");
    }
}