package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.rendering.PageDrawer; // Added import for PageDrawer
import org.apache.pdfbox.rendering.PageDrawerParameters; // Added import for PageDrawerParameters

public class PageDrawer_drawPage_Test {

    @Test
    public void drawPage_happyPath() throws IOException {
        Graphics2D g = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        PDRectangle pageSize = new PDRectangle();
        PageDrawerParameters parameters = new PageDrawerParameters(pageSize); // Create a valid PageDrawerParameters
        PageDrawer instance = new PageDrawer(parameters);
        Assertions.assertDoesNotThrow(() -> instance.drawPage(g, pageSize));
    }

    @Test
    public void drawPage_nullGraphics() throws Exception {
        PDRectangle pageSize = new PDRectangle();
        PageDrawerParameters parameters = new PageDrawerParameters(pageSize); // Create a valid PageDrawerParameters
        PageDrawer instance = new PageDrawer(parameters);
        Assertions.assertThrows(NullPointerException.class, () -> instance.drawPage(null, pageSize));
    }

    @Test
    public void drawPage_nullPageSize() throws Exception {
        Graphics2D g = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB).createGraphics();
        PageDrawerParameters parameters = new PageDrawerParameters(new PDRectangle()); // Create a valid PageDrawerParameters
        PageDrawer instance = new PageDrawer(parameters);
        Assertions.assertThrows(NullPointerException.class, () -> instance.drawPage(g, null));
    }
}