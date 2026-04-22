package org.apache.pdfbox.text;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDFTextStripperByArea_addRegion_Test {

    private PDFTextStripperByArea pdfTextStripperByArea;

    @BeforeEach
    void setUp() {
        pdfTextStripperByArea = new PDFTextStripperByArea();
    }

    @Test
    void testAddRegion() throws IOException { // Declare IOException here
        // Arrange
        String regionName = "header";
        Rectangle2D rectangle = new Rectangle2D.Double(0, 0, 100, 50);

        // Act
        pdfTextStripperByArea.addRegion(regionName, rectangle);

        // Assert
        List<String> regions = pdfTextStripperByArea.getRegions();

        // Verify that the region name was added
        assertTrue(regions.contains(regionName), "The region name should be added to the regions list.");
    }
}