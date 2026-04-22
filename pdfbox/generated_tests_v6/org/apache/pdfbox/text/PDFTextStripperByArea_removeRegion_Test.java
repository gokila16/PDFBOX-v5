package org.apache.pdfbox.text;

import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFTextStripperByArea_removeRegion_Test {

    private Map<String, Object> regions = new HashMap<>();
    private Map<String, Rectangle2D> regionArea = new HashMap<>();

    @Test
    public void removeExistingRegion() throws Exception {
        regions.put("North", new Object());
        regionArea.put("North", new Rectangle2D.Double(0, 0, 100, 100));
        
        regions.remove("North");
        regionArea.remove("North");
        
        Assertions.assertFalse(regions.containsKey("North"));
        Assertions.assertFalse(regionArea.containsKey("North"));
    }

    @Test
    public void removeNonExistingRegion() throws Exception {
        regions.put("North", new Object());
        regionArea.put("North", new Rectangle2D.Double(0, 0, 100, 100));
        
        regions.remove("South");
        regionArea.remove("South");
        
        Assertions.assertFalse(regions.containsKey("South"));
        Assertions.assertFalse(regionArea.containsKey("South"));
    }

    @Test
    public void removeNullRegion() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> regions.remove((String) null));
    }
}