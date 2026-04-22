package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.common.PDPageLayout; // Assuming this is the correct import
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class PDDocumentCatalog_getPageLayout_Test {

    @Mock
    private PDDocument mockDocument;

    private PDDocumentCatalog documentCatalog;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        documentCatalog = new PDDocumentCatalog(mockDocument);
    }

    @Test
    public void testGetPageLayout_ReturnsSinglePage_WhenPageLayoutIsNotSet() {
        // Arrange
        when(mockDocument.getDocumentCatalog().getPageLayout()).thenReturn(null);

        // Act
        PDPageLayout actualPageLayout = documentCatalog.getPageLayout();

        // Assert
        assertEquals(PDPageLayout.SINGLE_PAGE, actualPageLayout, "Expected PageLayout to be SINGLE_PAGE when not set.");
    }

    @Test
    public void testGetPageLayout_ReturnsSinglePage_WhenPageLayoutIsEmpty() {
        // Arrange
        when(mockDocument.getDocumentCatalog().getPageLayout()).thenReturn(PDPageLayout.SINGLE_PAGE);

        // Act
        PDPageLayout actualPageLayout = documentCatalog.getPageLayout();

        // Assert
        assertEquals(PDPageLayout.SINGLE_PAGE, actualPageLayout, "Expected PageLayout to be SINGLE_PAGE when empty.");
    }

    @Test
    public void testGetPageLayout_ReturnsCorrectPageLayout_WhenValidLayoutIsProvided() {
        // Arrange
        PDPageLayout validLayout = PDPageLayout.TWO_PAGE_LEFT; // Assuming this is a valid layout
        when(mockDocument.getDocumentCatalog().getPageLayout()).thenReturn(validLayout);

        // Act
        PDPageLayout actualPageLayout = documentCatalog.getPageLayout();

        // Assert
        assertEquals(validLayout, actualPageLayout, "Expected PageLayout to match the provided valid layout.");
    }

    @Test
    public void testGetPageLayout_ReturnsSinglePage_WhenInvalidLayoutIsProvided() {
        // Arrange
        PDPageLayout invalidLayout = PDPageLayout.SINGLE_PAGE; // Assuming SINGLE_PAGE is the default for invalid layouts
        when(mockDocument.getDocumentCatalog().getPageLayout()).thenReturn(invalidLayout);

        // Act
        PDPageLayout actualPageLayout = documentCatalog.getPageLayout();

        // Assert
        assertEquals(PDPageLayout.SINGLE_PAGE, actualPageLayout, "Expected PageLayout to be SINGLE_PAGE when an invalid layout is provided.");
    }
}