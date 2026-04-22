package org.apache.pdfbox.pdmodel.interactive.action;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDActionURI_getURI_Test {

    private PDActionURI actionURI;

    @BeforeEach
    void setUp() {
        actionURI = new PDActionURI();
    }

    @Test
    void testGetURI_WithValidURI() {
        // Arrange
        String expectedURI = "http://example.com";
        actionURI.setURI(expectedURI); // Assuming setURI is a valid method

        // Act
        String actualURI = actionURI.getURI();

        // Assert
        assertEquals(expectedURI, actualURI, "The URI should match the expected string.");
    }

    @Test
    void testGetURI_WithNullURI() {
        // Arrange
        actionURI.setURI(null); // Assuming setURI is a valid method

        // Act
        String actualURI = actionURI.getURI();

        // Assert
        assertNull(actualURI, "The URI should be null when no URI is set.");
    }
}