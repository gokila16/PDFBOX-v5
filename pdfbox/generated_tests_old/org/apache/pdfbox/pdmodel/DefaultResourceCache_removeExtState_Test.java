package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Assuming COSObject and PDExtendedGraphicsState are part of the org.apache.pdfbox.pdmodel package
// If they are in a different package, you need to import them accordingly.

class DefaultResourceCache_removeExtState_Test {

    private DefaultResourceCache resourceCache;
    private COSObject mockIndirect;

    @BeforeEach
    void setUp() {
        resourceCache = new DefaultResourceCache();
        mockIndirect = mock(COSObject.class);
    }

    @Test
    void testRemoveExtState_whenCalled_returnsNull() {
        // Act
        PDExtendedGraphicsState result = resourceCache.removeExtState(mockIndirect);

        // Assert
        assertNull(result, "Expected null to be returned when no state is associated with the indirect object");
    }
}