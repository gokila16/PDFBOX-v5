package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDResources_getProperties_Test {

    private PDResources pdResources;
    private COSName propertyName;

    @BeforeEach
    void setUp() {
        pdResources = new PDResources();
        propertyName = COSName.getPDFName("TestProperty");
    }

    @Test
    void testGetProperties_ReturnsNull_WhenPropertyDoesNotExist() {
        // Act
        Object result = pdResources.getProperties(propertyName); // Change to Object to avoid PDPropertyList

        // Assert
        assertNull(result, "The returned property should be null when no property exists.");
    }
}