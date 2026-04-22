package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;

class DefaultResourceCache_removeColorSpace_Test {

    private DefaultResourceCache defaultResourceCache;
    private COSObject mockIndirect;
    private PDColorSpace mockColorSpace;
    private Long objectKey;

    @BeforeEach
    void setUp() {
        defaultResourceCache = new DefaultResourceCache();
        mockIndirect = mock(COSObject.class);
        mockColorSpace = mock(PDColorSpace.class);
        objectKey = 12345L;

        // Set up the mock behavior
        when(mockIndirect.getKey()).thenReturn(new COSKey(objectKey));

        // Initialize the fields in a way that they can be accessed
        defaultResourceCache.setStableCacheEnabled(true);
        defaultResourceCache.setMaxRemovals(3);
        defaultResourceCache.setRemovedColorSpaces(new HashMap<>());
        defaultResourceCache.setStableColorSpaces(new HashSet<>());
        defaultResourceCache.setColorSpaces(new HashMap<>());
        defaultResourceCache.getColorSpaces().put(mockIndirect, new SoftReference<>(mockColorSpace));
    }

    @Test
    void testRemoveColorSpace_whenColorSpaceExistsAndNotRemoved() {
        // Act
        PDColorSpace result = defaultResourceCache.removeColorSpace(mockIndirect);

        // Assert
        assertNotNull(result, "Expected the color space to be returned.");
        assertSame(mockColorSpace, result, "Expected the returned color space to be the same as the mock.");
    }

    @Test
    void testRemoveColorSpace_whenColorSpaceDoesNotExist() {
        // Arrange
        when(mockIndirect.getKey()).thenReturn(null); // Simulate no key

        // Act
        PDColorSpace result = defaultResourceCache.removeColorSpace(mockIndirect);

        // Assert
        assertNull(result, "Expected the color space to be null when no key is present.");
    }
}