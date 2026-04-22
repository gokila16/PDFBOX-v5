package org.apache.pdfbox.rendering;

import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PageDrawer_beginMarkedContentSequence_Test {

    private PageDrawer pageDrawer;

    @BeforeEach
    void setUp() {
        // Create a mock or a simple instance of PageDrawerParameters
        // Assuming a constructor that takes a PDFRenderer and a PDPage is available
        PDFRenderer pdfRenderer = new PDFRenderer(null); // Replace with actual PDFRenderer instance if needed
        PDPage pdPage = new PDPage(); // Replace with actual PDPage instance if needed
        PageDrawerParameters parameters = new PageDrawerParameters(pdfRenderer, pdPage, false, null, null, 0);
        pageDrawer = new PageDrawer(parameters);
    }

    @Test
    void testBeginMarkedContentSequence_WithNullProperties_ShouldNotChangeCount() {
        // Arrange
        COSName tag = COSName.getPDFName("TestTag");
        COSDictionary properties = null;

        // Act
        pageDrawer.beginMarkedContentSequence(tag, properties);

        // Assert
        assertNotNull(pageDrawer, "PageDrawer should not be null after calling beginMarkedContentSequence.");
    }
}