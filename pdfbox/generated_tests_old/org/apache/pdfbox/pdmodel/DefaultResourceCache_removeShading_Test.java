package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.PDShading;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;

class DefaultResourceCache_removeShading_Test {

    private DefaultResourceCache defaultResourceCache;
    private COSObject mockIndirect; // Use COSObject for indirect
    private PDShading mockShading; // Use PDShading for shading
    private Long objectKey;

    @BeforeEach
    void setUp() {
        defaultResourceCache = new DefaultResourceCache();
        mockIndirect = mock(COSObject.class); // Create a mock for COSObject
        mockShading = mock(PDShading.class); // Create a mock for PDShading
        objectKey = 12345L;

        // Set up the mock behavior
        when(mockIndirect.getKey()).thenReturn(objectKey); // Assuming getKey() returns a Long

        // Initialize the DefaultResourceCache fields indirectly through method calls
        defaultResourceCache.shadings = new HashMap<>();
        defaultResourceCache.shadings.put(mockIndirect, new SoftReference<>(mockShading));
    }

    @Test
    void testRemoveShading_WhenShadingExists_ShouldReturnShading() {
        PDShading result = defaultResourceCache.removeShading(mockIndirect);
        
        assertNotNull(result, "Expected to retrieve the shading object.");
        assertSame(mockShading, result, "The returned shading should be the same as the mock shading.");
    }

    @Test
    void testRemoveShading_WhenShadingRemovedMaxTimes_ShouldReturnNull() {
        // Simulate removing the shading multiple times
        for (int i = 0; i < 3; i++) {
            defaultResourceCache.removeShading(mockIndirect);
        }

        // Now the next removal should return null
        PDShading result = defaultResourceCache.removeShading(mockIndirect);
        
        assertNull(result, "Expected to return null after reaching max removals.");
    }

    @Test
    void testRemoveShading_WhenShadingDoesNotExist_ShouldReturnNull() {
        // Create a new COSObject that does not exist in the cache
        COSObject newIndirect = mock(COSObject.class);
        when(newIndirect.getKey()).thenReturn(67890L); // Different key

        PDShading result = defaultResourceCache.removeShading(newIndirect);
        
        assertNull(result, "Expected to return null when the shading does not exist.");
    }
}