package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class PDDocumentCatalog_getPageMode_Test {

    @Mock
    private PDDocument mockDocument;

    @Mock
    private COSDictionary mockRoot;

    private PDDocumentCatalog documentCatalog;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        documentCatalog = new PDDocumentCatalog(mockDocument);
        when(mockDocument.getDocumentCatalog()).thenReturn(documentCatalog);
        when(documentCatalog.getCOSObject()).thenReturn(mockRoot);
    }

    @Test
    public void testGetPageMode_ReturnsCorrectPageMode_WhenPageModeIsSet() {
        // Arrange
        String expectedMode = "UseOutlines";
        when(mockRoot.getNameAsString(COSName.PAGE_MODE)).thenReturn(expectedMode);

        // Act
        String actualPageMode = documentCatalog.getPageModeAsString(); // Assuming you have a method to get it as a String

        // Assert
        assertEquals(expectedMode, actualPageMode, "Expected PageMode to be UseOutlines");
    }

    @Test
    public void testGetPageMode_ReturnsUseNone_WhenPageModeIsNull() {
        // Arrange
        when(mockRoot.getNameAsString(COSName.PAGE_MODE)).thenReturn(null);

        // Act
        String actualPageMode = documentCatalog.getPageModeAsString(); // Assuming you have a method to get it as a String

        // Assert
        assertEquals("UseNone", actualPageMode, "Expected PageMode to be UseNone when no mode is set");
    }

    @Test
    public void testGetPageMode_ReturnsUseNone_WhenPageModeIsInvalid() {
        // Arrange
        String invalidMode = "InvalidMode";
        when(mockRoot.getNameAsString(COSName.PAGE_MODE)).thenReturn(invalidMode);

        // Act
        String actualPageMode = documentCatalog.getPageModeAsString(); // Assuming you have a method to get it as a String

        // Assert
        assertEquals("UseNone", actualPageMode, "Expected PageMode to be UseNone for an invalid mode");
    }
}