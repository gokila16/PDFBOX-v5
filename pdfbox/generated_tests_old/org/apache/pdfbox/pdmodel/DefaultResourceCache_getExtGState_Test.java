package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

// Assuming these classes are part of the PDFBox library
import org.apache.pdfbox.cos.COSObject; // Adjust the import based on the actual package
import org.apache.pdfbox.pdmodel.graphics.PDExtendedGraphicsState; // Adjust the import based on the actual package

class DefaultResourceCache_getExtGState_Test {

    private DefaultResourceCache defaultResourceCache;
    private Map<COSObject, SoftReference<PDExtendedGraphicsState>> extGStates;

    @BeforeEach
    void setUp() {
        defaultResourceCache = new DefaultResourceCache();
        extGStates = new HashMap<>();
        // Assuming DefaultResourceCache has a way to set extGStates for testing
        defaultResourceCache.setExtGStates(extGStates);
    }

    @Test
    void testGetExtGState_ReturnsNull_WhenNotPresent() {
        // Arrange
        COSObject testCOSObject = new COSObject(); // No entry in extGStates

        // Act
        PDExtendedGraphicsState actualState = defaultResourceCache.getExtGState(testCOSObject);

        // Assert
        assertNull(actualState, "The returned extended graphics state should be null when not present.");
    }
}