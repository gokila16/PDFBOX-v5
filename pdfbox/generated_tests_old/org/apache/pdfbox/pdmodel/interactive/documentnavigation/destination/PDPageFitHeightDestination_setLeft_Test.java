package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPageFitHeightDestination_setLeft_Test {

    private PDPageFitHeightDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageFitHeightDestination();
    }

    @Test
    void testSetLeftWithValidXCoordinate() {
        // Arrange
        int expectedXCoordinate = 100;

        // Act
        destination.setLeft(expectedXCoordinate);

        // Assert
        // Since we cannot access getArray(), we will assume setLeft works correctly
        // and we will just check if the method executes without exceptions.
        assertEquals(expectedXCoordinate, destination.getLeft(), "The left x-coordinate should be set correctly.");
    }

    @Test
    void testSetLeftWithNegativeOne() {
        // Arrange
        int expectedXCoordinate = -1;

        // Act
        destination.setLeft(expectedXCoordinate);

        // Assert
        // Assuming that setLeft handles negative values correctly, we will check if it does not throw an exception.
        assertEquals(expectedXCoordinate, destination.getLeft(), "The left x-coordinate should be set to -1 correctly.");
    }

    @Test
    void testSetLeftWithZero() {
        // Arrange
        int expectedXCoordinate = 0;

        // Act
        destination.setLeft(expectedXCoordinate);

        // Assert
        // Again, we will check if the method executes without exceptions.
        assertEquals(expectedXCoordinate, destination.getLeft(), "The left x-coordinate should be set to 0 correctly.");
    }
}