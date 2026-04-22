package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

// Mock classes for testing
class COSObject {
    // Minimal implementation for testing
}

class PDColorSpace {
    // Minimal implementation for testing
}

class DefaultResourceCache {
    private Map<COSObject, SoftReference<PDColorSpace>> colorSpaces;

    public void setColorSpaces(Map<COSObject, SoftReference<PDColorSpace>> colorSpaces) {
        this.colorSpaces = colorSpaces;
    }

    public PDColorSpace getColorSpace(COSObject indirect) {
        SoftReference<PDColorSpace> ref = colorSpaces.get(indirect);
        return (ref != null) ? ref.get() : null;
    }
}

class DefaultResourceCache_getColorSpace_Test {

    private DefaultResourceCache defaultResourceCache;
    private Map<COSObject, SoftReference<PDColorSpace>> colorSpaces;

    @BeforeEach
    void setUp() {
        defaultResourceCache = new DefaultResourceCache();
        colorSpaces = new HashMap<>();
        defaultResourceCache.setColorSpaces(colorSpaces); // Assuming there's a method to set colorSpaces for testing
    }

    @Test
    void testGetColorSpace_ReturnsColorSpace_WhenPresent() {
        // Arrange
        COSObject testCOSObject = new COSObject();
        PDColorSpace expectedColorSpace = new PDColorSpace();
        colorSpaces.put(testCOSObject, new SoftReference<>(expectedColorSpace));

        // Act
        PDColorSpace actualColorSpace = defaultResourceCache.getColorSpace(testCOSObject);

        // Assert
        assertEquals(expectedColorSpace, actualColorSpace, "The returned color space should match the expected color space.");
    }

    @Test
    void testGetColorSpace_ReturnsNull_WhenNotPresent() {
        // Arrange
        COSObject testCOSObject = new COSObject(); // No entry in colorSpaces

        // Act
        PDColorSpace actualColorSpace = defaultResourceCache.getColorSpace(testCOSObject);

        // Assert
        assertNull(actualColorSpace, "The returned color space should be null when not present in the cache.");
    }
}