package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.cmap.CMap;
import org.apache.fontbox.cmap.CMapParser;
import org.apache.pdfbox.io.RandomAccessRead;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class CMapManager_getPredefinedCMap_Test {

    @Test
    public void getPredefinedCMap_happyPath() throws IOException {
        CMap cmap = CMapManager.getPredefinedCMap("test");
        Assertions.assertNotNull(cmap);
    }

    @Test
    public void getPredefinedCMap_cacheHit() throws IOException {
        CMapManager.getPredefinedCMap("test"); // Preload the cache
        CMap cmap = CMapManager.getPredefinedCMap("test");
        Assertions.assertNotNull(cmap);
    }

    @Test
    public void getPredefinedCMap_invalidCMapName() throws IOException {
        Assertions.assertThrows(IOException.class, () -> CMapManager.getPredefinedCMap("invalidCMapName"));
    }
}