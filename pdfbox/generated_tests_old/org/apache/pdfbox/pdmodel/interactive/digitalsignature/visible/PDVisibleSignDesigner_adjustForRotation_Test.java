package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDVisibleSignDesigner_adjustForRotation_Test {

    private PDVisibleSignDesigner visibleSignDesigner;

    @BeforeEach
    void setUp() {
        // Initialize the PDVisibleSignDesigner with appropriate parameters
        // Assuming the constructor takes a String, BufferedImage, and an int
        // Replace "someString" and "someBufferedImage" with actual values as needed
        visibleSignDesigner = new PDVisibleSignDesigner("someString", new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB), 0);
        
        // Set the dimensions and positions using the appropriate methods
        // Assuming these methods exist in the PDVisibleSignDesigner class
        visibleSignDesigner.setPageWidth(500);
        visibleSignDesigner.setPageHeight(700);
        visibleSignDesigner.setImageWidth(100);
        visibleSignDesigner.setImageHeight(50);
        visibleSignDesigner.setXAxis(200);
        visibleSignDesigner.setYAxis(300);
    }

    @Test
    void testAdjustForRotation_90Degrees() {
        visibleSignDesigner.setRotation(90);
        visibleSignDesigner.adjustForRotation();

        // After rotation of 90 degrees, we expect the following values
        assertEquals(300, visibleSignDesigner.getXAxis(), "X-axis should be adjusted correctly for 90 degrees rotation");
        assertEquals(400, visibleSignDesigner.getYAxis(), "Y-axis should be adjusted correctly for 90 degrees rotation");
    }

    @Test
    void testAdjustForRotation_180Degrees() {
        visibleSignDesigner.setRotation(180);
        visibleSignDesigner.adjustForRotation();

        // After rotation of 180 degrees, we expect the following values
        assertEquals(400, visibleSignDesigner.getXAxis(), "X-axis should be adjusted correctly for 180 degrees rotation");
        assertEquals(650, visibleSignDesigner.getYAxis(), "Y-axis should be adjusted correctly for 180 degrees rotation");
    }

    @Test
    void testAdjustForRotation_270Degrees() {
        visibleSignDesigner.setRotation(270);
        visibleSignDesigner.adjustForRotation();

        // After rotation of 270 degrees, we expect the following values
        assertEquals(200, visibleSignDesigner.getXAxis(), "X-axis should be adjusted correctly for 270 degrees rotation");
        assertEquals(100, visibleSignDesigner.getYAxis(), "Y-axis should be adjusted correctly for 270 degrees rotation");
    }

    @Test
    void testAdjustForRotation_0Degrees() {
        visibleSignDesigner.setRotation(0);
        visibleSignDesigner.adjustForRotation();

        // After rotation of 0 degrees, the values should remain unchanged
        assertEquals(200, visibleSignDesigner.getXAxis(), "X-axis should remain unchanged for 0 degrees rotation");
        assertEquals(300, visibleSignDesigner.getYAxis(), "Y-axis should remain unchanged for 0 degrees rotation");
    }
}