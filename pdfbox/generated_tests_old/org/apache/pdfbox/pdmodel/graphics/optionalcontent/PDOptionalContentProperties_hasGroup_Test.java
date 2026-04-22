package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PDOptionalContentProperties_hasGroup_Test {

    private PDOptionalContentProperties optionalContentProperties;

    @BeforeEach
    void setUp() {
        optionalContentProperties = new PDOptionalContentProperties();
        // Create PDOptionalContentGroup instances for testing
        PDOptionalContentGroup group1 = new PDOptionalContentGroup("Layer1");
        PDOptionalContentGroup group2 = new PDOptionalContentGroup("Layer2");
        
        // Add groups to the optional content properties
        optionalContentProperties.addGroup(group1);
        optionalContentProperties.addGroup(group2);
    }

    @Test
    void testHasGroup_WhenGroupExists_ShouldReturnTrue() {
        // Arrange
        String existingGroupName = "Layer1";

        // Act
        boolean result = optionalContentProperties.hasGroup(existingGroupName);

        // Assert
        assertTrue(result, "Expected hasGroup to return true for existing group: " + existingGroupName);
    }

    @Test
    void testHasGroup_WhenGroupDoesNotExist_ShouldReturnFalse() {
        // Arrange
        String nonExistingGroupName = "Layer3";

        // Act
        boolean result = optionalContentProperties.hasGroup(nonExistingGroupName);

        // Assert
        assertFalse(result, "Expected hasGroup to return false for non-existing group: " + nonExistingGroupName);
    }

    @Test
    void testHasGroup_WhenGroupNameIsNull_ShouldReturnFalse() {
        // Act
        boolean result = optionalContentProperties.hasGroup(null);

        // Assert
        assertFalse(result, "Expected hasGroup to return false for null group name");
    }
}