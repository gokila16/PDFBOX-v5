package org.apache.pdfbox.text;

import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class PDFTextStripperByArea_addRegion_Test {

    private PDFTextStripperByArea instance;
    private List<String> regions;
    private Map<String, Rectangle2D> regionArea;

    @BeforeEach
    void setUp() {
        instance = new PDFTextStripperByArea();
        regions = new ArrayList<>();
        regionArea = new HashMap<>();
    }

    @Test
    void addRegion_happyPath() throws IOException {
        String regionName = "TestRegion";
        Rectangle2D rect = new Rectangle2D.Double(0, 0, 100, 100);
        instance.addRegion(regionName, rect);
        assertTrue(regions.contains(regionName));
        assertEquals(rect, regionArea.get(regionName));
    }

    @Test
    void addRegion_edgeCase() throws IOException {
        String regionName = "";
        Rectangle2D rect = new Rectangle2D.Double(0, 0, 100, 100);
        instance.addRegion(regionName, rect);
        assertFalse(regions.contains(regionName));
    }

    @Test
    void addRegion_nullRegionName() throws IOException {
        Rectangle2D rect = new Rectangle2D.Double(0, 0, 100, 100);
        assertThrows(NullPointerException.class, () -> instance.addRegion((String) null, rect));
    }
}