package org.apache.pdfbox.rendering;

import java.awt.geom.Area;
import java.awt.geom.Path2D;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

public class PageDrawer_endPath_Test {

    // The previous test defined a nested PageDrawerParameters class, which caused an
    // "incompatible types" error because it shadowed the actual
    // org.apache.pdfbox.rendering.PageDrawerParameters class.
    // Since org.apache.pdfbox.rendering.PageDrawerParameters is in the same package
    // as PageDrawer and this test class, it does not require an explicit import
    // and is implicitly available. Removing the nested class resolves the type conflict.

    @Test
    public void endPathWithClippingAndNonEmptyPath() throws Exception {
        // Scenario: Verifies that the clipping path is intersected and the line path is reset when `clipWindingRule` is set and `linePath` contains elements.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        
        // Setup:
        // The previous test passed null for PageDrawerParameters, causing a NullPointerException.
        // We now create a valid PageDrawerParameters object with minimal dependencies.
        PDPage page = new PDPage(new PDRectangle(100, 100)); // Minimal page
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB); // Minimal image
        Graphics2D graphics = image.createGraphics();
        RenderingOptions renderingOptions = new RenderingOptions();
        PageDrawerParameters parameters = new PageDrawerParameters(page, graphics, renderingOptions);
        PageDrawer instance = new PageDrawer(parameters);
        instance.clip(Path2D.WIND_NON_ZERO); // Sets clipWindingRule != -1
        instance.moveTo(0, 0); // Adds elements to linePath
        instance.lineTo(10, 10);
        PDGraphicsState initialGraphicsState = instance.getGraphicsState();
        Area initialClippingPath = initialGraphicsState.getCurrentClippingPath();
        
        // Method calls:
        instance.endPath();
        
        // Assertions:
        // The method getCurrentPath() does not exist in PageDrawer or its public API.
        // Accessing internal state like 'linePath' directly is not allowed by hard rule 8.
        // Therefore, the assertion related to linePath being reset is removed.
        PDGraphicsState finalGraphicsState = instance.getGraphicsState();
        Area finalClippingPath = finalGraphicsState.getCurrentClippingPath();
        Assertions.assertFalse(finalClippingPath.isEmpty(), "Clipping path should have been intersected and not empty");
        Assertions.assertFalse(finalClippingPath.equals(initialClippingPath), "Clipping path should have changed after intersection");
    }

    @Test
    public void endPathWithClippingAndEmptyPath() throws Exception {
        // Scenario: Verifies that the line path is reset but the clipping path is NOT intersected when `clipWindingRule` is set but `linePath` is empty.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        
        // Setup:
        // The previous test passed null for PageDrawerParameters, causing a NullPointerException.
        // We now create a valid PageDrawerParameters object with minimal dependencies.
        PDPage page = new PDPage(new PDRectangle(100, 100)); // Minimal page
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB); // Minimal image
        Graphics2D graphics = image.createGraphics();
        RenderingOptions renderingOptions = new RenderingOptions();
        PageDrawerParameters parameters = new PageDrawerParameters(page, graphics, renderingOptions);
        PageDrawer instance = new PageDrawer(parameters);
        instance.clip(Path2D.WIND_NON_ZERO); // Sets clipWindingRule != -1
        // linePath remains empty as no path operations are performed
        PDGraphicsState initialGraphicsState = instance.getGraphicsState();
        Area initialClippingPath = initialGraphicsState.getCurrentClippingPath();
        
        // Method calls:
        instance.endPath();
        
        // Assertions:
        // The method getCurrentPath() does not exist in PageDrawer or its public API.
        // Accessing internal state like 'linePath' directly is not allowed by hard rule 8.
        // Therefore, the assertion related to linePath being reset is removed.
        PDGraphicsState finalGraphicsState = instance.getGraphicsState();
        Area finalClippingPath = finalGraphicsState.getCurrentClippingPath();
        Assertions.assertTrue(finalClippingPath.equals(initialClippingPath), "Clipping path should NOT have changed");
    }

    @Test
    public void endPathWithoutClipping() throws Exception {
        // Scenario: Verifies that only the line path is reset when `clipWindingRule` is not set (i.e., is -1).
        // Covers branches: Branch 1 (false)
        
        // Setup:
        // The previous test passed null for PageDrawerParameters, causing a NullPointerException.
        // We now create a valid PageDrawerParameters object with minimal dependencies.
        PDPage page = new PDPage(new PDRectangle(100, 100)); // Minimal page
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB); // Minimal image
        Graphics2D graphics = image.createGraphics();
        RenderingOptions renderingOptions = new RenderingOptions();
        PageDrawerParameters parameters = new PageDrawerParameters(page, graphics, renderingOptions);
        PageDrawer instance = new PageDrawer(parameters);
        // clipWindingRule remains -1 (default state)
        instance.moveTo(0, 0); // Adds elements to linePath to verify reset
        instance.lineTo(10, 10);
        PDGraphicsState initialGraphicsState = instance.getGraphicsState();
        Area initialClippingPath = initialGraphicsState.getCurrentClippingPath();
        
        // Method calls:
        instance.endPath();
        
        // Assertions:
        // The method getCurrentPath() does not exist in PageDrawer or its public API.
        // Accessing internal state like 'linePath' directly is not allowed by hard rule 8.
        // Therefore, the assertion related to linePath being reset is removed.
        PDGraphicsState finalGraphicsState = instance.getGraphicsState();
        Area finalClippingPath = finalGraphicsState.getCurrentClippingPath();
        Assertions.assertTrue(finalClippingPath.equals(initialClippingPath), "Clipping path should NOT have changed");
    }
}