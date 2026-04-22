package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSObject; // Import the correct COSObject class
import org.apache.pdfbox.pdmodel.PDPropertyList; // Import the correct PDPropertyList class

class DefaultResourceCache_getProperties_Test {

    private DefaultResourceCache defaultResourceCache;
    private Map<COSObject, SoftReference<PDPropertyList>> properties;

    @BeforeEach
    void setUp() {
        properties = new HashMap<>();
        defaultResourceCache = new DefaultResourceCache(properties);
    }

    @Test
    void testGetProperties_ReturnsNull_WhenNoPropertiesStored() {
        // Arrange
        COSObject testObject = new COSObject(); // Use the correct COSObject

        // Act
        PDPropertyList result = defaultResourceCache.getProperties(testObject);

        // Assert
        assertNull(result, "Expected null when no properties are stored for the given COSObject.");
    }

    @Test
    void testGetProperties_ReturnsStoredProperties_WhenPropertiesExist() {
        // Arrange
        COSObject testObject = new COSObject(); // Use the correct COSObject
        PDPropertyList expectedPropertyList = new PDPropertyList();
        properties.put(testObject, new SoftReference<>(expectedPropertyList));

        // Act
        PDPropertyList result = defaultResourceCache.getProperties(testObject);

        // Assert
        assertEquals(expectedPropertyList, result, "Expected to retrieve the stored PDPropertyList for the given COSObject.");
    }

    @Test
    void testGetProperties_ReturnsNull_WhenPropertiesHaveBeenGarbageCollected() {
        // Arrange
        COSObject testObject = new COSObject(); // Use the correct COSObject
        PDPropertyList propertyList = new PDPropertyList();
        properties.put(testObject, new SoftReference<>(propertyList));

        // Simulate garbage collection
        propertyList = null;
        System.gc(); // Request garbage collection

        // Act
        PDPropertyList result = defaultResourceCache.getProperties(testObject);

        // Assert
        assertNull(result, "Expected null when the properties have been garbage collected.");
    }
}