package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.RenderingHints;
import java.awt.geom.GeneralPath;
import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PageDrawer_fillAndStrokePath_Test {

    private PageDrawer pageDrawer;
    private GeneralPath mockLinePath;

    @BeforeEach
    void setUp() {
        // Mocking the required parameters for PageDrawerParameters constructor
        PDFRenderer mockRenderer = mock(PDFRenderer.class);
        PDPage mockPage = mock(PDPage.class);
        boolean mockBoolean = false; // or true, depending on your needs
        RenderDestination mockDestination = mock(RenderDestination.class);
        RenderingHints mockHints = new RenderingHints(null); // Use appropriate hints if needed
        float mockFloat = 1.0f; // Use appropriate float value if needed

        // Create PageDrawerParameters with the required constructor
        PageDrawerParameters parameters = new PageDrawerParameters(mockRenderer, mockPage, mockBoolean, mockDestination, mockHints, mockFloat);
        pageDrawer = new PageDrawer(parameters);
        mockLinePath = mock(GeneralPath.class);
    }

    @Test
    void testFillAndStrokePath_WithEvenOddWindingRule() throws IOException {
        int windingRule = GeneralPath.WIND_EVEN_ODD;

        // Call the method under test
        pageDrawer.fillAndStrokePath(windingRule);

        // Verify that fillPath was called with the correct winding rule
        verify(pageDrawer, times(1)).fillPath(windingRule);

        // Verify that linePath was cloned
        verify(mockLinePath, times(1)).clone();

        // Verify that strokePath was called after filling
        verify(pageDrawer, times(1)).strokePath();
    }

    @Test
    void testFillAndStrokePath_WithNonZeroWindingRule() throws IOException {
        int windingRule = GeneralPath.WIND_NON_ZERO;

        // Call the method under test
        pageDrawer.fillAndStrokePath(windingRule);

        // Verify that fillPath was called with the correct winding rule
        verify(pageDrawer, times(1)).fillPath(windingRule);

        // Verify that linePath was cloned
        verify(mockLinePath, times(1)).clone();

        // Verify that strokePath was called after filling
        verify(pageDrawer, times(1)).strokePath();
    }

    @Test
    void testFillAndStrokePath_ThrowsIOException() {
        int windingRule = GeneralPath.WIND_EVEN_ODD;

        // Simulate an IOException when filling the path
        doThrow(new IOException("IO error")).when(pageDrawer).fillPath(windingRule);

        // Assert that an IOException is thrown
        assertThrows(IOException.class, () -> {
            pageDrawer.fillAndStrokePath(windingRule);
        });
    }
}