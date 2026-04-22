package org.apache.pdfbox.pdmodel.graphics.form;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PDFormXObject_getResources_Test {

    private PDFormXObject pdFormXObject;

    @BeforeEach
    void setUp() {
        pdFormXObject = mock(PDFormXObject.class);
    }

    @Test
    void testGetResources_WithValidResources() {
        // Arrange
        COSDictionary resourcesDictionary = new COSDictionary();
        COSDictionary innerResources = new COSDictionary();
        resourcesDictionary.setItem(COSName.RESOURCES, innerResources);
        when(pdFormXObject.getCOSObject()).thenReturn(resourcesDictionary);
        
        // Act
        PDResources resources = pdFormXObject.getResources();
        
        // Assert
        assertNotNull(resources, "Expected resources to be not null when valid resources are present.");
    }

    @Test
    void testGetResources_WithEmptyResources() {
        // Arrange
        COSDictionary resourcesDictionary = new COSDictionary();
        resourcesDictionary.setItem(COSName.RESOURCES, new COSDictionary());
        when(pdFormXObject.getCOSObject()).thenReturn(resourcesDictionary);
        
        // Act
        PDResources resources = pdFormXObject.getResources();
        
        // Assert
        assertNotNull(resources, "Expected resources to be not null when resources key exists but is empty.");
    }

    @Test
    void testGetResources_WithNoResources() {
        // Arrange
        COSDictionary resourcesDictionary = new COSDictionary();
        when(pdFormXObject.getCOSObject()).thenReturn(resourcesDictionary);
        
        // Act
        PDResources resources = pdFormXObject.getResources();
        
        // Assert
        assertNull(resources, "Expected resources to be null when no resources are available.");
    }
}