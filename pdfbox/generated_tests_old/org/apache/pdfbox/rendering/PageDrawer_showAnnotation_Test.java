package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PageDrawer_showAnnotation_Test {

    private PageDrawer pageDrawer;
    private PDAnnotation mockAnnotation;
    private PDPage mockPage;
    private Graphics2D mockGraphics;
    private PageDrawerParameters parameters;

    @BeforeEach
    void setUp() {
        // Create mock objects
        mockAnnotation = mock(PDAnnotation.class);
        mockPage = mock(PDPage.class);
        mockGraphics = mock(Graphics2D.class);
        
        // Create a mock PDFRenderer and RenderDestination if needed
        PDFRenderer mockRenderer = mock(PDFRenderer.class);
        RenderDestination mockDestination = mock(RenderDestination.class);
        // Create PageDrawerParameters with required parameters
        parameters = new PageDrawerParameters(mockRenderer, mockPage, false, mockDestination, new java.awt.RenderingHints(null), 1.0f);
        
        // Initialize PageDrawer with parameters
        pageDrawer = new PageDrawer(parameters);
    }

    @Test
    void testShowAnnotation_WithValidAnnotation_ShouldRenderAnnotation() throws IOException {
        // Arrange
        PDAppearanceDictionary mockAppearance = mock(PDAppearanceDictionary.class);
        when(mockAnnotation.getAppearance()).thenReturn(mockAppearance);
        when(mockAppearance.getNormalAppearance()).thenReturn(mockAppearance);
        when(mockAnnotation.isNoRotate()).thenReturn(false);
        
        // Act
        pageDrawer.showAnnotation(mockAnnotation);
        
        // Assert
        verify(mockGraphics, times(1)).rotate(anyDouble(), anyDouble(), anyDouble());
        verify(mockGraphics, times(1)).setTransform(any(AffineTransform.class));
        verify(mockAnnotation, times(1)).constructAppearances(any());
    }

    @Test
    void testShowAnnotation_WithNoAppearance_ShouldConstructAppearances() throws IOException {
        // Arrange
        when(mockAnnotation.getAppearance()).thenReturn(null);
        when(mockAnnotation.isNoRotate()).thenReturn(false);
        
        // Act
        pageDrawer.showAnnotation(mockAnnotation);
        
        // Assert
        verify(mockAnnotation, times(1)).constructAppearances(any());
    }

    @Test
    void testShowAnnotation_WithNoRotateAndRotation_ShouldHandleRotation() throws IOException {
        // Arrange
        when(mockAnnotation.getAppearance()).thenReturn(mock(PDAppearanceDictionary.class));
        when(mockAnnotation.isNoRotate()).thenReturn(true);
        when(mockPage.getRotation()).thenReturn(90);
        when(mockAnnotation.getRectangle()).thenReturn(new PDRectangle(0, 0, 100, 100));
        
        // Act
        pageDrawer.showAnnotation(mockAnnotation);
        
        // Assert
        verify(mockGraphics, times(1)).rotate(90, 0, 100);
        verify(mockAnnotation, times(1)).constructAppearances();
    }

    @Test
    void testShowAnnotation_WithSkippedAnnotation_ShouldNotRender() throws IOException {
        // Arrange
        when(mockAnnotation.getAppearance()).thenReturn(mock(PDAppearanceDictionary.class));
        when(mockAnnotation.isNoRotate()).thenReturn(false);
        
        // Act
        pageDrawer.showAnnotation(mockAnnotation);
        
        // Assert
        verify(mockGraphics, never()).rotate(anyDouble(), anyDouble(), anyDouble());
        verify(mockAnnotation, never()).constructAppearances();
    }
}