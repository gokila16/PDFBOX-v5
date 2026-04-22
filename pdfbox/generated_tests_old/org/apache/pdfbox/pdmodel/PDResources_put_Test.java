package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDResources_put_Test {

    private PDResources resources;

    @BeforeEach
    void setUp() {
        resources = new PDResources();
    }

    // Simple implementation of COSObjectable for testing purposes
    private static class TestCOSObjectable implements COSObjectable {
        private final COSDictionary dictionary;

        public TestCOSObjectable() {
            this.dictionary = new COSDictionary();
        }

        @Override
        public COSDictionary getCOSObject() {
            return dictionary;
        }
    }

    @Test
    void testPut_NewResource() {
        // Arrange
        COSName resourceType = COSName.getPDFName("XObject");
        COSName resourceName = COSName.getPDFName("Image1");
        COSObjectable resourceObject = new TestCOSObjectable(); // Use the test implementation

        // Act
        resources.put(resourceType, resourceName, resourceObject);

        // Assert
        COSDictionary resourceDictionary = resources.getCOSObject().getDictionary(resourceType);
        assertNotNull(resourceDictionary, "The resource dictionary should not be null.");
    }

    @Test
    void testPut_ExistingResource() {
        // Arrange
        COSName resourceType = COSName.getPDFName("Font");
        COSName resourceName = COSName.getPDFName("Font1");
        COSObjectable initialResourceObject = new TestCOSObjectable(); // Use the test implementation
        COSObjectable updatedResourceObject = new TestCOSObjectable(); // Use the test implementation

        // Act
        resources.put(resourceType, resourceName, initialResourceObject);
        resources.put(resourceType, resourceName, updatedResourceObject);

        // Assert
        COSDictionary resourceDictionary = resources.getCOSObject().getDictionary(resourceType);
        assertNotNull(resourceDictionary, "The resource dictionary should not be null.");
    }
}