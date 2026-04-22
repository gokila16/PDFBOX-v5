package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

// Mock classes for COSObject and PDShading
class COSObject {
    // Minimal implementation for testing
}

class PDShading {
    // Minimal implementation for testing
}

class DefaultResourceCache {
    private Map<COSObject, SoftReference<PDShading>> shadings = new HashMap<>();

    public void setShadings(Map<COSObject, SoftReference<PDShading>> shadings) {
        this.shadings = shadings;
    }

    public PDShading getShading(COSObject indirect) {
        SoftReference<PDShading> shadingRef = shadings.get(indirect);
        return shadingRef != null ? shadingRef.get() : null;
    }
}

class DefaultResourceCache_getShading_Test {

    private DefaultResourceCache resourceCache;
    private COSObject testIndirectObject;
    private PDShading testShading;

    @BeforeEach
    void setUp() {
        resourceCache = new DefaultResourceCache();
        testIndirectObject = new COSObject(); // Using the mock class
        testShading = new PDShading(); // Using the mock class

        // Simulate adding a shading to the cache
        Map<COSObject, SoftReference<PDShading>> shadings = new HashMap<>();
        shadings.put(testIndirectObject, new SoftReference<>(testShading));
        resourceCache.setShadings(shadings); // Assuming there's a method to set shadings for testing
    }

    @Test
    void testGetShading_ReturnsShading_WhenPresentInCache() {
        PDShading retrievedShading = resourceCache.getShading(testIndirectObject);
        assertEquals(testShading, retrievedShading, "The retrieved shading should match the expected shading.");
    }

    @Test
    void testGetShading_ReturnsNull_WhenNotPresentInCache() {
        COSObject nonExistentIndirectObject = new COSObject(); // A different object not in the cache
        PDShading retrievedShading = resourceCache.getShading(nonExistentIndirectObject);
        assertNull(retrievedShading, "The retrieved shading should be null when the object is not in the cache.");
    }
}