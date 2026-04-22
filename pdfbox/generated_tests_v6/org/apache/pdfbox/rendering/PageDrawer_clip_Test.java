package org.apache.pdfbox.rendering;

import org.apache.pdfbox.pdmodel.graphics.state.PDSoftMask;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PageDrawer_clip_Test {

    private PageDrawer pageDrawer;

    @BeforeEach
    void setUp() {
        pageDrawer = new PageDrawer((PageDrawerParameters) null);
    }

    @Test
    void clipValidWindingRule() throws Exception {
        int windingRule = 0;
        pageDrawer.clip(windingRule);
        assertEquals(0, pageDrawer.getClipWindingRule());
    }

    @Test
    void clipNegativeWindingRule() throws Exception {
        int windingRule = -1;
        pageDrawer.clip(windingRule);
        assertEquals(-1, pageDrawer.getClipWindingRule());
    }

    @Test
    void clipLargeWindingRule() throws Exception {
        int windingRule = Integer.MAX_VALUE;
        pageDrawer.clip(windingRule);
        assertEquals(Integer.MAX_VALUE, pageDrawer.getClipWindingRule());
    }
}