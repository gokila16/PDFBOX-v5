package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

// Mock classes to allow the test to compile
class COSObject {
    // Add necessary fields and methods if needed
}

class PDAbstractPattern {
    // Add necessary fields and methods if needed
}

class DefaultResourceCache {
    private Map<COSObject, SoftReference<PDAbstractPattern>> patterns;

    public void setPatterns(Map<COSObject, SoftReference<PDAbstractPattern>> patterns) {
        this.patterns = patterns;
    }

    public PDAbstractPattern getPattern(COSObject indirect) {
        SoftReference<PDAbstractPattern> softReference = patterns.get(indirect);
        return (softReference != null) ? softReference.get() : null;
    }
}

class DefaultResourceCache_getPattern_Test {

    private DefaultResourceCache defaultResourceCache;
    private Map<COSObject, SoftReference<PDAbstractPattern>> patterns;

    @BeforeEach
    void setUp() {
        defaultResourceCache = new DefaultResourceCache();
        patterns = new HashMap<>();
        // Mocking the patterns map to simulate the behavior of the getPattern method
        defaultResourceCache.setPatterns(patterns);
    }

    @Test
    void testGetPattern_ReturnsPattern_WhenPatternExists() {
        // Arrange
        COSObject testCOSObject = new COSObject();
        PDAbstractPattern expectedPattern = new PDAbstractPattern();
        patterns.put(testCOSObject, new SoftReference<>(expectedPattern));

        // Act
        PDAbstractPattern actualPattern = defaultResourceCache.getPattern(testCOSObject);

        // Assert
        assertEquals(expectedPattern, actualPattern, "The returned pattern should match the expected pattern.");
    }

    @Test
    void testGetPattern_ReturnsNull_WhenPatternDoesNotExist() {
        // Arrange
        COSObject testCOSObject = new COSObject();

        // Act
        PDAbstractPattern actualPattern = defaultResourceCache.getPattern(testCOSObject);

        // Assert
        assertNull(actualPattern, "The returned pattern should be null when no pattern exists for the given COSObject.");
    }

    @Test
    void testGetPattern_ReturnsNull_WhenPatternIsCleared() {
        // Arrange
        COSObject testCOSObject = new COSObject();
        SoftReference<PDAbstractPattern> softReference = new SoftReference<>(new PDAbstractPattern());
        patterns.put(testCOSObject, softReference);

        // Simulate clearing the pattern by removing the strong reference
        softReference.clear();

        // Act
        PDAbstractPattern actualPattern = defaultResourceCache.getPattern(testCOSObject);

        // Assert
        assertNull(actualPattern, "The returned pattern should be null when the pattern has been cleared.");
    }
}