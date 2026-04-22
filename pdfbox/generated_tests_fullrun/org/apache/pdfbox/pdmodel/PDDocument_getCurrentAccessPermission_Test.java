package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;

public class PDDocument_getCurrentAccessPermission_Test {

    @Test
    public void getCurrentAccessPermission_initialAccessPermissionIsNull() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();

        // Method calls:
        AccessPermission result = document.getCurrentAccessPermission();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isOwnerPermission());
    }

    @Test
    public void getCurrentAccessPermission_accessPermissionAlreadySet() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        // First call to ensure accessPermission is not null
        document.getCurrentAccessPermission(); 

        // Method calls:
        AccessPermission firstResult = document.getCurrentAccessPermission();
        AccessPermission secondResult = document.getCurrentAccessPermission();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
        Assertions.assertTrue(secondResult.isOwnerPermission());
    }
}