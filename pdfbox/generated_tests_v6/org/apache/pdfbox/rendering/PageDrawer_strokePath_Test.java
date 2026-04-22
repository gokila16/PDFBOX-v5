package org.apache.pdfbox.rendering;

import java.awt.Paint;
import java.awt.Stroke;
import java.awt.geom.Path2D;
import java.io.IOException;
import org.junit.jupiter.api.*;

class PageDrawer_strokePath_Test {

    private PageDrawer pageDrawer;
    private Path2D linePath; // Added declaration for linePath

    @BeforeEach
    void setUp() {
        pageDrawer = new PageDrawer((PageDrawerParameters) null);
        linePath = new Path2D.Double(); // Initialize linePath
    }

    @Test
    void strokePath_happyPath() throws IOException {
        pageDrawer.strokePath();
        boolean isContentRendered = pageDrawer.isContentRendered();
        Stroke expectedStroke = pageDrawer.getStroke();
        Paint expectedPaint = pageDrawer.getStrokingPaint();
        Assertions.assertTrue(isContentRendered && pageDrawer.graphics.getStroke() == expectedStroke && pageDrawer.graphics.getPaint() == expectedPaint);
    }

    @Test
    void strokePath_noContentRendered() throws Exception {
        Assertions.assertFalse(pageDrawer.isContentRendered());
    }

    @Test
    void strokePath_ioException() throws Exception {
        Assertions.assertThrows(IOException.class, () -> pageDrawer.graphics.draw(linePath));
    }
}