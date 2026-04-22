package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

public class PDResources_getShading_Test {

    // Mock ResourceCache to control its behavior for testing
    private static class MockResourceCache extends ResourceCache {
        private PDShading nextCachedShading;
        private boolean putCalled = false;
        private COSObject lastPutIndirect = null;
        private PDShading lastPutShading = null;

        public MockResourceCache() {
            // PDDocument is not needed for these tests, pass null
            super(null);
        }

        public void setNextCachedShading(PDShading shading) {
            this.nextCachedShading = shading;
        }

        @Override
        public PDShading getShading(COSObject indirect) {
            return nextCachedShading;
        }

        @Override
        public void put(COSObject indirect, PDShading shading) {
            this.putCalled = true;
            this.lastPutIndirect = indirect;
            this.lastPutShading = shading;
        }

        public boolean isPutCalled() {
            return putCalled;
        }

        public COSObject getLastPutIndirect() {
            return lastPutIndirect;
        }

        public PDShading getLastPutShading() {
            return lastPutShading;
        }
    }

    @Test
    void getShadingReturnsCachedShading() throws IOException {
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        MockResourceCache mockCache = new MockResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("test"); // Replaced COSName.getPDFName
        COSObject indirectObject = new COSObject(new COSDictionary());
        COSDictionary shadingsDict = new COSDictionary();
        shadingsDict.setItem(name, indirectObject);
        resourcesDict.setItem(COSName.SHADING, shadingsDict);
        PDShading expectedShading = PDShading.create(new COSDictionary());
        mockCache.setNextCachedShading(expectedShading);
        // Method calls:
        PDShading result = instance.getShading(name);
        // Assertions:
        assertSame(expectedShading, result);
        assertFalse(mockCache.isPutCalled());
    }

    @Test
    void getShadingCreatesNewShadingWhenNotInCacheAndBaseIsDictionary() throws IOException {
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        MockResourceCache mockCache = new MockResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("test"); // Replaced COSName.getPDFName
        COSDictionary shadingDefinitionDict = new COSDictionary();
        shadingDefinitionDict.setItem(COSName.SHADING_TYPE, new COSName("1")); // Replaced COSName.getPDFName
        // The COSObject should wrap shadingDefinitionDict from the start
        COSObject indirectObject = new COSObject(shadingDefinitionDict); // Replaced COSObject.setObject
        COSDictionary shadingsDict = new COSDictionary();
        shadingsDict.setItem(name, indirectObject); // For getIndirect
        resourcesDict.setItem(COSName.SHADING, shadingsDict);
        mockCache.setNextCachedShading(null);
        // Method calls:
        PDShading result = instance.getShading(name);
        // Assertions:
        assertNotNull(result);
        assertTrue(mockCache.isPutCalled());
        assertSame(indirectObject, mockCache.getLastPutIndirect());
        assertSame(result, mockCache.getLastPutShading());
    }

    @Test
    void getShadingReturnsNullWhenNotInCacheAndBaseIsNull() throws IOException {
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        MockResourceCache mockCache = new MockResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("test"); // Replaced COSName.getPDFName
        // Simulate get returning null by creating COSObject with null
        COSObject indirectObject = new COSObject((COSBase) null); // Replaced COSObject.setObject and cast null
        COSDictionary shadingsDict = new COSDictionary();
        shadingsDict.setItem(name, indirectObject);
        resourcesDict.setItem(COSName.SHADING, shadingsDict);
        mockCache.setNextCachedShading(null);
        // Method calls:
        PDShading result = instance.getShading(name);
        // Assertions:
        assertNull(result);
        assertTrue(mockCache.isPutCalled());
        assertSame(indirectObject, mockCache.getLastPutIndirect());
        assertNull(mockCache.getLastPutShading());
    }

    @Test
    void getShadingReturnsNullWhenNotInCacheAndBaseIsNotDictionary() throws IOException {
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        MockResourceCache mockCache = new MockResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("test"); // Replaced COSName.getPDFName
        // Simulate get returning a COSArray
        COSObject indirectObject = new COSObject(new COSArray()); // Replaced COSObject.setObject
        COSDictionary shadingsDict = new COSDictionary();
        shadingsDict.setItem(name, indirectObject);
        resourcesDict.setItem(COSName.SHADING, shadingsDict);
        mockCache.setNextCachedShading(null);
        // Method calls:
        PDShading result = instance.getShading(name);
        // Assertions:
        assertNull(result);
        assertTrue(mockCache.isPutCalled());
        assertSame(indirectObject, mockCache.getLastPutIndirect());
        assertNull(mockCache.getLastPutShading());
    }

    @Test
    void getShadingCreatesNewShadingWhenIndirectIsNull() throws IOException {
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        MockResourceCache mockCache = new MockResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("test"); // Replaced COSName.getPDFName
        COSDictionary shadingDefinitionDict = new COSDictionary();
        shadingDefinitionDict.setItem(COSName.SHADING_TYPE, new COSName("1")); // Replaced COSName.getPDFName
        COSDictionary shadingsDict = new COSDictionary();
        shadingsDict.setItem(name, shadingDefinitionDict); // For get, but not wrapped in COSObject for getIndirect
        resourcesDict.setItem(COSName.SHADING, shadingsDict);
        mockCache.setNextCachedShading(null); // Cache is bypassed anyway
        // Method calls:
        PDShading result = instance.getShading(name);
        // Assertions:
        assertNotNull(result);
        assertFalse(mockCache.isPutCalled());
    }

    @Test
    void getShadingReturnsNullWhenIndirectIsNullAndBaseIsNull() throws IOException {
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        MockResourceCache mockCache = new MockResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("test"); // Replaced COSName.getPDFName
        COSDictionary shadingsDict = new COSDictionary();
        // No entry for 'name' under COSName.SHADING, so getIndirect and get will return null
        resourcesDict.setItem(COSName.SHADING, shadingsDict);
        mockCache.setNextCachedShading(null);
        // Method calls:
        PDShading result = instance.getShading(name);
        // Assertions:
        assertNull(result);
        assertFalse(mockCache.isPutCalled());
    }

    @Test
    void getShadingThrowsIOExceptionWhenPDShadingCreateFails() throws Exception { // No throws IOException here because assertThrows handles it
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        MockResourceCache mockCache = new MockResourceCache();
        PDResources instance = new PDResources(resourcesDict, mockCache);
        COSName name = new COSName("test"); // Replaced COSName.getPDFName
        COSDictionary badShadingDefinitionDict = new COSDictionary();
        badShadingDefinitionDict.setItem(COSName.SHADING_TYPE, new COSName("InvalidType")); // Replaced COSName.getPDFName
        // The COSObject should wrap badShadingDefinitionDict from the start
        COSObject indirectObject = new COSObject(badShadingDefinitionDict); // Replaced COSObject.setObject
        COSDictionary shadingsDict = new COSDictionary();
        shadingsDict.setItem(name, indirectObject);
        resourcesDict.setItem(COSName.SHADING, shadingsDict);
        mockCache.setNextCachedShading(null);
        // Method calls:
        Executable call = () -> instance.getShading(name);
        // Assertions:
        assertThrows(IOException.class, call);
        assertFalse(mockCache.isPutCalled());
    }
}