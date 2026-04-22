package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PDPageFitRectangleDestination_setLeft_Test {

    private PDPageFitRectangleDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageFitRectangleDestination();
    }

    @Test
    void testSetLeftWithValidXCoordinate() {
        // Arrange
        int expectedXCoordinate = 100;

        // Act & Assert
        assertDoesNotThrow(() -> destination.setLeft(expectedXCoordinate), 
            "Setting a valid x-coordinate should not throw an exception.");
    }

    @Test
    void testSetLeftWithNegativeOne() {
        // Arrange
        int expectedXCoordinate = -1;

        // Act & Assert
        assertDoesNotThrow(() -> destination.setLeft(expectedXCoordinate), 
            "Setting -1 as x-coordinate should not throw an exception.");
    }

    @Test
    void testSetLeftWithZero() {
        // Arrange
        int expectedXCoordinate = 0;

        // Act & Assert
        assertDoesNotThrow(() -> destination.setLeft(expectedXCoordinate), 
            "Setting zero as x-coordinate should not throw an exception.");
    }
}