package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.cmap.CMap;
import org.apache.fontbox.cmap.CMapParser;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CMapManager_getPredefinedCMap_Test {

    @Test
    public void getPredefinedCMap_firstCallPopulatesCacheThenSecondCallHitsCache() throws IOException {
        String cMapName = "Identity-H";

        // First call: cache miss, parse, and cache
        CMap cmap1 = CMapManager.getPredefinedCMap(cMapName);

        // Second call: cache hit
        CMap cmap2 = CMapManager.getPredefinedCMap(cMapName);

        Assertions.assertNotNull(cmap1);
        Assertions.assertEquals("Identity-H", cmap1.getName());
        Assertions.assertNotNull(cmap2);
        Assertions.assertEquals("Identity-H", cmap2.getName());
        Assertions.assertSame(cmap1, cmap2);
    }

    @Test
    public void getPredefinedCMap_parseFailsWithIOException() throws Exception {
        String cMapName = "NonExistentCMap";

        // Calling the method with an invalid CMap name should result in an IOException
        Assertions.assertThrows(IOException.class, () -> CMapManager.getPredefinedCMap(cMapName));
    }
}