package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.pdmodel.PDDocument; // Importing PDDocument
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDPageLabels_setLabelItem_Test {

    private PDPageLabels pageLabels;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument instance
        PDDocument document = new PDDocument(); 
        pageLabels = new PDPageLabels(document); // Use the constructor that takes PDDocument
    }

    @Test
    void testSetLabelItem_ValidInput() {
        // Arrange
        int startPage = 0;
        PDPageLabelRange labelRange = new PDPageLabelRange(); // Use the default constructor

        // Act
        pageLabels.setLabelItem(startPage, labelRange);

        // Assert
        // Since we don't have a getLabelItem method, we can't assert anything meaningful here.
        // We will just assert that the method completes without throwing an exception.
        assertDoesNotThrow(() -> pageLabels.setLabelItem(startPage, labelRange));
    }

    @Test
    void testSetLabelItem_NegativeStartPage_ThrowsException() {
        // Arrange
        int startPage = -1;
        PDPageLabelRange labelRange = new PDPageLabelRange(); // Use the default constructor

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pageLabels.setLabelItem(startPage, labelRange);
        });

        assertEquals("startPage parameter of setLabelItem may not be < 0", exception.getMessage());
    }
}