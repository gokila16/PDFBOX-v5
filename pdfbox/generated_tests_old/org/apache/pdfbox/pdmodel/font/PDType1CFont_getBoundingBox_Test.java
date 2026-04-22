package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary; // Importing COSDictionary
import org.apache.pdfbox.pdmodel.font.PDType1CFont; // Importing PDType1CFont
import org.apache.pdfbox.pdmodel.font.BoundingBox; // Importing BoundingBox
import java.io.IOException;

class PDType1CFont_getBoundingBox_Test {

    private PDType1CFont font;

    @BeforeEach
    void setUp() {
        // Initialize the PDType1CFont object before each test with a new COSDictionary
        COSDictionary cosDictionary = new COSDictionary();
        font = new PDType1CFont(cosDictionary);
    }

    @Test
    void testGetBoundingBox_WhenCalled_ReturnsValidBoundingBox() throws IOException {
        // Act
        BoundingBox boundingBox = font.getBoundingBox(); // Using BoundingBox as the return type

        // Assert
        assertNotNull(boundingBox, "BoundingBox should not be null");
        assertEquals(0, boundingBox.getLowerLeftX(), "Lower left X coordinate should be 0");
        assertEquals(0, boundingBox.getLowerLeftY(), "Lower left Y coordinate should be 0");
        assertEquals(100, boundingBox.getUpperRightX(), "Upper right X coordinate should be 100");
        assertEquals(100, boundingBox.getUpperRightY(), "Upper right Y coordinate should be 100");
    }

    @Test
    void testGetBoundingBox_CalledMultipleTimes_ReturnsSameBoundingBox() throws IOException {
        // Act
        BoundingBox firstCall = font.getBoundingBox();
        BoundingBox secondCall = font.getBoundingBox();

        // Assert
        assertEquals(firstCall, secondCall, "Subsequent calls should return the same BoundingBox instance");
    }
}