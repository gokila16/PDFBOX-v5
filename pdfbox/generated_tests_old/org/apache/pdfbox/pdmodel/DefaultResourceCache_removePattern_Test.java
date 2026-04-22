package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;

class DefaultResourceCache_removePattern_Test {

    private DefaultResourceCache resourceCache;
    private Object mockIndirect; // Using Object as a placeholder for COSObject
    private Object mockPattern; // Using Object as a placeholder for PDAbstractPattern

    @BeforeEach
    void setUp() {
        resourceCache = new DefaultResourceCache();
        mockIndirect = new Object(); // Replace with actual mock if available
        mockPattern = new Object(); // Replace with actual mock if available
        
        // Set up the stable cache and patterns
        // Assuming these fields are accessible via methods or are public
        resourceCache.setStableCacheEnabled(true);
        resourceCache.setMaxRemovals(3);
        resourceCache.setRemovedPatterns(new HashMap<>());
        resourceCache.setStablePatterns(new HashSet<>());
        resourceCache.setPatterns(new HashMap<>());
        
        // Add a pattern to the cache
        resourceCache.getPatterns().put(mockIndirect, mockPattern);
    }

    @Test
    void testRemovePattern_whenPatternExists_shouldReturnPattern() {
        Object result = resourceCache.removePattern(mockIndirect);
        
        assertNotNull(result, "Expected to retrieve the pattern from the cache.");
        assertSame(mockPattern, result, "The retrieved pattern should be the same as the one added.");
    }

    @Test
    void testRemovePattern_whenPatternDoesNotExist_shouldReturnNull() {
        Object anotherIndirect = new Object(); // Another mock object
        
        Object result = resourceCache.removePattern(anotherIndirect);
        
        assertNull(result, "Expected to return null when the pattern does not exist in the cache.");
    }

    @Test
    void testRemovePattern_whenMaxRemovalsReached_shouldAddToStablePatterns() {
        // Simulate reaching the max removals
        resourceCache.getRemovedPatterns().put(1L, 3); // Set counter to max removals
        
        Object result = resourceCache.removePattern(mockIndirect);
        
        assertNull(result, "Expected to return null when max removals are reached.");
        assertTrue(resourceCache.getStablePatterns().contains(1L), "Expected the object key to be added to stable patterns.");
    }

    @Test
    void testRemovePattern_whenStableCacheDisabled_shouldReturnPattern() {
        resourceCache.setStableCacheEnabled(false); // Disable stable cache
        
        Object result = resourceCache.removePattern(mockIndirect);
        
        assertNotNull(result, "Expected to retrieve the pattern from the cache even when stable cache is disabled.");
        assertSame(mockPattern, result, "The retrieved pattern should be the same as the one added.");
    }
}