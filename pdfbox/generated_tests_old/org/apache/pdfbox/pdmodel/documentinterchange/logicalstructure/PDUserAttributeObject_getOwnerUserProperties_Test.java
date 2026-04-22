package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class PDUserAttributeObject_getOwnerUserProperties_Test {

    private PDUserAttributeObject userAttributeObject;

    @BeforeEach
    void setUp() {
        // Create a new instance of PDUserAttributeObject
        userAttributeObject = new PDUserAttributeObject();
        // No properties are set, so we expect an empty list
    }

    @Test
    void testGetOwnerUserProperties_ReturnsEmptyListWhenNoPropertiesSet() {
        // Act
        List<PDUserProperty> userProperties = userAttributeObject.getOwnerUserProperties();

        // Assert
        assertNotNull(userProperties, "The user properties list should not be null.");
        assertEquals(0, userProperties.size(), "The user properties list should be empty.");
    }
}