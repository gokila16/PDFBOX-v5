package org.apache.pdfbox.printing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.awt.print.PageFormat;
import java.awt.print.Paper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

// Ensure to import the necessary classes from PDFBox
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDFPageable_getPageFormat_Test {

    private PDFPageable pdfPageable;
    private PDDocument mockDocument;

    @BeforeEach
    public void setUp() {
        // Create a mock PDDocument
        mockDocument = Mockito.mock(PDDocument.class);
        pdfPageable = new PDFPageable(mockDocument);
    }

    @Test
    public void testGetPageFormatForPortraitPage() {
        // Arrange
        int pageIndex = 0;
        PDPage mockPage = Mockito.mock(PDPage.class);
        PDRectangle mediaBox = new PDRectangle(200, 300); // Width < Height for portrait
        PDRectangle cropBox = new PDRectangle(10, 10, 180, 280);
        
        Mockito.when(mockDocument.getPage(pageIndex)).thenReturn(mockPage);
        Mockito.when(PDFPrintable.getRotatedMediaBox(mockPage)).thenReturn(mediaBox);
        Mockito.when(PDFPrintable.getRotatedCropBox(mockPage)).thenReturn(cropBox);

        // Act
        PageFormat pageFormat = pdfPageable.getPageFormat(pageIndex);

        // Assert
        assertNotNull(pageFormat);
        assertEquals(PageFormat.PORTRAIT, pageFormat.getOrientation());
        
        Paper paper = pageFormat.getPaper();
        assertEquals(200, paper.getWidth(), 0.01);
        assertEquals(300, paper.getHeight(), 0.01);
        assertEquals(10, paper.getImageableX(), 0.01);
        assertEquals(10, paper.getImageableY(), 0.01);
        assertEquals(180, paper.getImageableWidth(), 0.01);
        assertEquals(280, paper.getImageableHeight(), 0.01);
    }

    @Test
    public void testGetPageFormatForLandscapePage() {
        // Arrange
        int pageIndex = 1;
        PDPage mockPage = Mockito.mock(PDPage.class);
        PDRectangle mediaBox = new PDRectangle(300, 200); // Width > Height for landscape
        PDRectangle cropBox = new PDRectangle(10, 10, 280, 180);
        
        Mockito.when(mockDocument.getPage(pageIndex)).thenReturn(mockPage);
        Mockito.when(PDFPrintable.getRotatedMediaBox(mockPage)).thenReturn(mediaBox);
        Mockito.when(PDFPrintable.getRotatedCropBox(mockPage)).thenReturn(cropBox);

        // Act
        PageFormat pageFormat = pdfPageable.getPageFormat(pageIndex);

        // Assert
        assertNotNull(pageFormat);
        assertEquals(PageFormat.LANDSCAPE, pageFormat.getOrientation());
        
        Paper paper = pageFormat.getPaper();
        assertEquals(300, paper.getWidth(), 0.01);
        assertEquals(200, paper.getHeight(), 0.01);
        assertEquals(10, paper.getImageableX(), 0.01);
        assertEquals(10, paper.getImageableY(), 0.01);
        assertEquals(280, paper.getImageableWidth(), 0.01);
        assertEquals(180, paper.getImageableHeight(), 0.01);
    }
}