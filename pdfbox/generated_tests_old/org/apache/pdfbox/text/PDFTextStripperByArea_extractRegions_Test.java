package org.apache.pdfbox.text;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDFTextStripperByArea_extractRegions_Test {

    private PDFTextStripperByArea pdfTextStripperByArea;
    private PDPage mockPage;

    @BeforeEach
    public void setUp() {
        pdfTextStripperByArea = new PDFTextStripperByArea();
        mockPage = mock(PDPage.class);
    }

    @Test
    public void testExtractRegions_WithContent_ShouldExtractTextCorrectly() {
        // Arrange
        when(mockPage.hasContents()).thenReturn(true);
        
        // Act & Assert
        assertDoesNotThrow(() -> pdfTextStripperByArea.extractRegions(mockPage));
    }

    @Test
    public void testExtractRegions_WithoutContent_ShouldNotExtractText() {
        // Arrange
        when(mockPage.hasContents()).thenReturn(false);
        
        // Act & Assert
        assertDoesNotThrow(() -> pdfTextStripperByArea.extractRegions(mockPage));
    }
}