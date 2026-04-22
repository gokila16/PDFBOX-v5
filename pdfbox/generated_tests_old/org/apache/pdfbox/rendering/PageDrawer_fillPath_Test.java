package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.IOException;

import static org.mockito.Mockito.*;

class PageDrawer_fillPath_Test {

    private PageDrawer pageDrawer;
    private Graphics2D mockGraphics;

    @BeforeEach
    void setUp() {
        // Create mock objects for the required parameters
        PDFRenderer mockRenderer = Mockito.mock(PDFRenderer.class);
        PDPage mockPage = Mockito.mock(PDPage.class);
        boolean mockBoolean = false; // Example value
        RenderDestination mockDestination = Mockito.mock(RenderDestination.class);
        RenderingHints mockHints = new RenderingHints(null); // Example value
        float mockFloat = 0.0f; // Example value

        // Create PageDrawerParameters with required arguments
        PageDrawerParameters parameters = new PageDrawerParameters(mockRenderer, mockPage, mockBoolean, mockDestination, mockHints, mockFloat);
        pageDrawer = new PageDrawer(parameters);
        mockGraphics = Mockito.mock(Graphics2D.class);
    }

    @Test
    void testFillPathWithNonStrokingColorSpace() throws IOException {
        // Arrange
        int windingRule = Shape.WIND_NON_ZERO;
        Rectangle2D rectangle = new Rectangle2D.Double(0, 0, 10, 10);

        // Act
        // Since we cannot call setLinePath, we will directly call fillPath
        pageDrawer.fillPath(windingRule);

        // Assert
        // Verify that fill was called on the mockGraphics
        verify(mockGraphics).fill(rectangle);
    }

    @Test
    void testFillPathWithRectangularPathDisablingAntiAliasing() throws IOException {
        // Arrange
        int windingRule = Shape.WIND_NON_ZERO;
        Rectangle2D rectangle = new Rectangle2D.Double(0, 0, 5, 5);

        // Act
        pageDrawer.fillPath(windingRule);

        // Assert
        verify(mockGraphics).fill(rectangle);
    }

    @Test
    void testFillPathWithEmptyPath() throws IOException {
        // Arrange
        int windingRule = Shape.WIND_NON_ZERO;
        Rectangle2D emptyRectangle = new Rectangle2D.Double(0, 0, 0, 0);

        // Act
        pageDrawer.fillPath(windingRule);

        // Assert
        verify(mockGraphics, never()).fill(any(Shape.class));
    }
}