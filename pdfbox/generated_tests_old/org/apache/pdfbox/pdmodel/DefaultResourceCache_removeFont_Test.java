package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class DefaultResourceCache_removeFont_Test {

    private DefaultResourceCache resourceCache;
    private COSObject mockCOSObject;
    private PDFont mockPDFont;
    private Long objectKey;

    @BeforeEach
    void setUp() {
        resourceCache = new DefaultResourceCache();
        // Initialize the resourceCache without accessing private fields directly

        // Mocking COSObject and PDFont
        mockCOSObject = Mockito.mock(COSObject.class);
        mockPDFont = Mockito.mock(PDFont.class);
        objectKey = 12345L;

        // Setting up the mock behavior
        when(mockCOSObject.getKey()).thenReturn(new COSKey(objectKey));
        // Directly using a HashMap to simulate the fonts cache
        resourceCache.fonts = new HashMap<>();
        resourceCache.fonts.put(mockCOSObject, new SoftReference<>(mockPDFont));
    }

    @Test
    void testRemoveFont_WhenFontIsPresent_ShouldReturnFont() {
        // Act
        PDFont returnedFont = resourceCache.removeFont(mockCOSObject);

        // Assert
        assertNotNull(returnedFont, "Expected to return the font when it is present in the cache.");
        assertSame(mockPDFont, returnedFont, "Returned font should be the same as the one added to the cache.");
    }

    @Test
    void testRemoveFont_WhenFontIsRemovedMultipleTimes_ShouldAddToStableFonts() {
        // Act
        for (int i = 0; i < 4; i++) {
            resourceCache.removeFont(mockCOSObject);
        }

        // Assert
        assertTrue(resourceCache.stableFonts.contains(objectKey), "Object key should be added to stable fonts after max removals.");
        assertFalse(resourceCache.removedFonts.containsKey(objectKey), "Removed fonts should not contain the object key after reaching max removals.");
    }

    @Test
    void testRemoveFont_WhenFontIsNotPresent_ShouldReturnNull() {
        // Arrange
        COSObject anotherCOSObject = Mockito.mock(COSObject.class);
        when(anotherCOSObject.getKey()).thenReturn(new COSKey(67890L));

        // Act
        PDFont returnedFont = resourceCache.removeFont(anotherCOSObject);

        // Assert
        assertNull(returnedFont, "Expected to return null when the font is not present in the cache.");
    }
}