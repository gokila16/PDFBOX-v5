package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.ref.SoftReference;

class DefaultResourceCache_removeXObject_Test {

    private DefaultResourceCache resourceCache;
    private COSObject mockIndirect; // Using COSObject as required
    private PDXObject mockXObject; // Using PDXObject as required

    @BeforeEach
    void setUp() {
        resourceCache = new DefaultResourceCache();
        mockIndirect = mock(COSObject.class); // Mocking COSObject
        mockXObject = mock(PDXObject.class); // Mocking PDXObject
        
        // Assuming there is a method to add XObjects to the cache
        // This is a placeholder for the actual method to add XObjects
        // resourceCache.addXObject(mockIndirect, new SoftReference<>(mockXObject));
    }

    @Test
    void testRemoveXObject_WhenObjectIsPresent_ShouldReturnXObject() {
        // Arrange
        // Assuming there is a method to add XObjects to the cache
        // This is a placeholder for the actual method to add XObjects
        resourceCache.addXObject(mockIndirect, new SoftReference<>(mockXObject));

        // Act
        PDXObject result = resourceCache.removeXObject(mockIndirect);

        // Assert
        assertNotNull(result, "Expected to retrieve the XObject when it is present in the cache.");
        assertSame(mockXObject, result, "The retrieved XObject should be the same as the one added.");
    }

    @Test
    void testRemoveXObject_WhenObjectIsNotPresent_ShouldReturnNull() {
        // Act
        PDXObject result = resourceCache.removeXObject(mockIndirect);

        // Assert
        assertNull(result, "Expected to return null when the XObject is not present in the cache.");
    }
}