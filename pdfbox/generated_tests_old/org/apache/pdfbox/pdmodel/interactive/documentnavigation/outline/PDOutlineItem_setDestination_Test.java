package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageXYZDestination;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDOutlineItem_setDestination_Test {

    private PDOutlineItem outlineItem;
    private PDPage testPage;

    @BeforeEach
    void setUp() {
        outlineItem = new PDOutlineItem();
        testPage = new PDPage();
    }

    @Test
    void testSetDestination_WithValidPage_SetsDestinationCorrectly() {
        // Act
        outlineItem.setDestination(testPage); // Directly use the testPage

        // Assert
        PDPage resultDestination = outlineItem.getDestination(); // Assuming getDestination returns PDPage
        assertEquals(testPage, resultDestination, "The destination page should match the provided page.");
    }

    @Test
    void testSetDestination_WithNullPage_DoesNotSetDestination() {
        // Act
        outlineItem.setDestination(null);

        // Assert
        assertEquals(null, outlineItem.getDestination(), "The destination should be null when a null page is provided.");
    }
}