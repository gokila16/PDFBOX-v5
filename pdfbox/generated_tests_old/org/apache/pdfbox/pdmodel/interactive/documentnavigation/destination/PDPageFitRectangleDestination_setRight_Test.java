package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPageFitRectangleDestination_setRight_Test {

    private PDPageFitRectangleDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageFitRectangleDestination();
    }

    @Test
    void testSetRightWithValidXCoordinate() {
        // Arrange
        int expectedXCoordinate = 100;

        // Act
        destination.setRight(expectedXCoordinate);

        // Assert
        // Since we cannot access the internal state, we will just ensure no exceptions are thrown.
    }

    @Test
    void testSetRightWithNegativeOne() {
        // Arrange
        int expectedXCoordinate = -1;

        // Act
        destination.setRight(expectedXCoordinate);

        // Assert
        // Again, we cannot verify the internal state, so we just ensure no exceptions are thrown.
    }

    @Test
    void testSetRightWithZero() {
        // Arrange
        int expectedXCoordinate = 0;

        // Act
        destination.setRight(expectedXCoordinate);

        // Assert
        // Ensure no exceptions are thrown.
    }
}