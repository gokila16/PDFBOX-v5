package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

class PDPage_setResources_Test {

    private PDPage testPage;

    @BeforeEach
    void setUp() {
        testPage = new PDPage();
    }

    @Test
    void testSetResources_WithNullResources() {
        // Arrange
        testPage.setResources(null); // Set resources to null

        // Act
        Object retrievedResources = testPage.getCOSObject().getDictionaryObject(COSName.RESOURCES);

        // Assert
        assertNull(retrievedResources, "The resources should be removed when set to null.");
    }
}