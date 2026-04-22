package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDType3Font_getResources_Test {

    private PDType3Font pdType3Font;
    private COSDictionary mockDictionary;

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary with a RESOURCES entry
        mockDictionary = new COSDictionary();
        COSDictionary resourcesDict = new COSDictionary();
        mockDictionary.setItem(COSName.RESOURCES, resourcesDict);
        
        // Initialize PDType3Font with the mock dictionary
        pdType3Font = new PDType3Font(mockDictionary);
    }

    @Test
    void testGetResources_WhenResourcesAreNull_ShouldInitializeAndReturnResources() {
        // Act
        PDResources resources = pdType3Font.getResources();

        // Assert
        assertNotNull(resources, "Expected resources to be initialized and not null");
        // Assuming that the getCOSObject method returns the COSDictionary
        assertEquals(mockDictionary.getDictionaryObject(COSName.RESOURCES), resources.getCOSObject(), "Expected resources to match the dictionary entry");
    }

    @Test
    void testGetResources_WhenResourcesAreAlreadyInitialized_ShouldReturnExistingResources() {
        // First call to initialize resources
        PDResources initialResources = pdType3Font.getResources();

        // Act: Call getResources again
        PDResources returnedResources = pdType3Font.getResources();

        // Assert: Ensure the same instance is returned
        assertEquals(initialResources, returnedResources, "Expected the same resources instance to be returned");
    }
}