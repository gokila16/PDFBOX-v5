package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.ref.SoftReference;
import java.util.HashMap;

class DefaultResourceCache_removeProperties_Test {

    private DefaultResourceCache defaultResourceCache;

    @Mock
    private COSObject mockIndirect;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        defaultResourceCache = new DefaultResourceCache();
        // Initialize the properties map to avoid NullPointerException
        defaultResourceCache.properties = new HashMap<>();
        defaultResourceCache.removedProperties = new HashMap<>();
        defaultResourceCache.stableProperties = new HashMap<>();
    }

    @Test
    void testRemoveProperties_WhenObjectKeyIsNull_ShouldReturnNull() {
        // Arrange
        when(mockIndirect.getKey()).thenReturn(null);

        // Act
        PDPropertyList result = defaultResourceCache.removeProperties(mockIndirect);

        // Assert
        assertNull(result, "Expected result to be null when object key is null");
    }

    @Test
    void testRemoveProperties_WhenObjectKeyIsPresentAndNotInStableProperties_ShouldRemoveAndReturnPropertyList() {
        // Arrange
        Long objectKey = 123L;
        when(mockIndirect.getKey()).thenReturn(new COSKey(objectKey));
        PDPropertyList propertyList = new PDPropertyList();
        defaultResourceCache.properties.put(mockIndirect, new SoftReference<>(propertyList));

        // Act
        PDPropertyList result = defaultResourceCache.removeProperties(mockIndirect);

        // Assert
        assertNotNull(result, "Expected to return the PDPropertyList when it exists");
        assertEquals(propertyList, result, "Expected returned PDPropertyList to match the one stored");
    }

    @Test
    void testRemoveProperties_WhenMaxRemovalsReached_ShouldAddToStableProperties() {
        // Arrange
        Long objectKey = 456L;
        when(mockIndirect.getKey()).thenReturn(new COSKey(objectKey));
        defaultResourceCache.removedProperties.put(objectKey, 3); // Simulate max removals reached
        defaultResourceCache.stableProperties.put(objectKey, true); // Simulate already in stable properties

        // Act
        PDPropertyList result = defaultResourceCache.removeProperties(mockIndirect);

        // Assert
        assertNull(result, "Expected result to be null when max removals reached");
        assertTrue(defaultResourceCache.stableProperties.containsKey(objectKey), "Expected object key to be added to stable properties");
    }
}