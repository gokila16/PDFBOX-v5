package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDDocument_getCurrentAccessPermission_Test {

    private PDDocument pdfDocument;

    @BeforeEach
    void setUp() {
        pdfDocument = new PDDocument();
    }

    @Test
    void testGetCurrentAccessPermission() {
        // Act
        Object accessPermission = pdfDocument.getCurrentAccessPermission();

        // Assert
        assertNotNull(accessPermission, "AccessPermission should not be null");
    }
}