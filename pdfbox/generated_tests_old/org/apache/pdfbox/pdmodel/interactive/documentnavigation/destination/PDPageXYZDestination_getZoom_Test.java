package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPageXYZDestination_getZoom_Test {

    private PDPageXYZDestination pdPageXYZDestination;

    @BeforeEach
    void setUp() {
        // Initialize the PDPageXYZDestination with a COSArray containing test data
        COSArray cosArray = new COSArray();
        pdPageXYZDestination = new PDPageXYZDestination(cosArray);
    }

    @Test
    void testGetZoom_ReturnsCorrectZoomValue_WhenZoomIsSet() {
        // Arrange
        float expectedZoom = 1.5f;
        COSFloat zoomNumber = new COSFloat(expectedZoom); // Use COSFloat instead of COSNumber
        pdPageXYZDestination.getCOSObject().add(zoomNumber); // Add zoom value to the COSObject

        // Act
        float actualZoom = pdPageXYZDestination.getZoom();

        // Assert
        assertEquals(expectedZoom, actualZoom, "The zoom value should match the expected value.");
    }

    @Test
    void testGetZoom_ReturnsNegativeOne_WhenZoomIsNotSet() {
        // Arrange
        // No zoom value is added to the array, simulating the absence of a zoom setting

        // Act
        float actualZoom = pdPageXYZDestination.getZoom();

        // Assert
        assertEquals(-1, actualZoom, "The zoom value should return -1 when not set.");
    }

    @Test
    void testGetZoom_ReturnsNegativeOne_WhenZoomIsNotNumber() {
        // Arrange
        COSBase nonNumberObject = COSNull.NULL; // Use COSNull to represent a non-number object
        pdPageXYZDestination.getCOSObject().add(nonNumberObject); // Add non-number to the COSObject

        // Act
        float actualZoom = pdPageXYZDestination.getZoom();

        // Assert
        assertEquals(-1, actualZoom, "The zoom value should return -1 when the object is not a COSNumber.");
    }
}