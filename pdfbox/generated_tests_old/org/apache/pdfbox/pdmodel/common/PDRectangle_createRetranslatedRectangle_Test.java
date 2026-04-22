package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDRectangle_createRetranslatedRectangle_Test {

    private PDRectangle originalRectangle;

    @BeforeEach
    void setUp() {
        // Initialize the original rectangle with specific dimensions
        originalRectangle = new PDRectangle();
        originalRectangle.setUpperRightX(400);
        originalRectangle.setUpperRightY(400);
    }

    @Test
    void testCreateRetranslatedRectangle() {
        // Create a retranslated rectangle
        PDRectangle retranslatedRectangle = originalRectangle.createRetranslatedRectangle();

        // Assert that the new rectangle has the expected dimensions
        assertEquals(0, retranslatedRectangle.getLowerLeftX(), "The lower left x-coordinate should be 0.");
        assertEquals(0, retranslatedRectangle.getLowerLeftY(), "The lower left y-coordinate should be 0.");
        assertEquals(400, retranslatedRectangle.getUpperRightX(), "The upper right x-coordinate should be 400.");
        assertEquals(400, retranslatedRectangle.getUpperRightY(), "The upper right y-coordinate should be 400.");
    }
}