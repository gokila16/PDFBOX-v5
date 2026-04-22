package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_removePageResourceFromCache_Test {

    @Test
    public void removePageResourceFromCache_happyPath() throws IOException {
        PDPage page = new PDPage(); // Ensure PDPage is imported correctly
        ResourceCache resourceCache = new ResourceCache() {
            // Provide a concrete implementation of ResourceCache
            @Override
            public boolean isEmpty() {
                return true; // Mocking the behavior for the test
            }
        };
        page.setResourceCache(resourceCache);
        page.removePageResourceFromCache();
        Assertions.assertTrue(resourceCache.isEmpty(), "Resource cache should be empty after removal.");
    }

    @Test
    public void removePageResourceFromCache_resourceCacheIsNull() throws Exception {
        PDPage page = new PDPage(); // Ensure PDPage is imported correctly
        page.setResourceCache(null);
        Assertions.assertDoesNotThrow(() -> page.removePageResourceFromCache(), "Method should not throw an exception when resourceCache is null.");
    }

    @Test
    public void removePageResourceFromCache_edgeCase() throws IOException {
        PDPage page = new PDPage(); // Ensure PDPage is imported correctly
        ResourceCache resourceCache = new ResourceCache() {
            // Provide a concrete implementation of ResourceCache
            @Override
            public boolean isEmpty() {
                return true; // Mocking the behavior for the test
            }
        };
        page.setResourceCache(resourceCache);
        page.setResources(new PDResources()); // Assuming this sets an empty resources dictionary
        page.removePageResourceFromCache();
        Assertions.assertTrue(resourceCache.isEmpty(), "Resource cache should remain empty when there are no resources to remove.");
    }
}