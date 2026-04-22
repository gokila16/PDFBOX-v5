package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPageXYZDestination_setLeft_Test {

    private PDPageXYZDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageXYZDestination();
    }

    @Test
    void testSetLeftWithValidXCoordinate() {
        // Arrange
        int expectedXCoordinate = 100;

        // Act
        destination.setLeft(expectedXCoordinate);

        // Assert
        // Assuming there is a method to retrieve the left coordinate, replace `getLeft()` with the actual method if it exists
        assertEquals(expectedXCoordinate, destination.getLeft(), "The left x-coordinate should be set to the provided value.");
    }

    @Test
    void testSetLeftWithNegativeOne() {
        // Arrange
        int expectedXCoordinate = -1;

        // Act
        destination.setLeft(expectedXCoordinate);

        // Assert
        // Assuming there is a method to retrieve the left coordinate, replace `getLeft()` with the actual method if it exists
        assertEquals(-1, destination.getLeft(), "The left x-coordinate should be set to -1 when -1 is provided.");
    }

    @Test
    void testSetLeftWithZero() {
        // Arrange
        int expectedXCoordinate = 0;

        // Act
        destination.setLeft(expectedXCoordinate);

        // Assert
        // Assuming there is a method to retrieve the left coordinate, replace `getLeft()` with the actual method if it exists
        assertEquals(expectedXCoordinate, destination.getLeft(), "The left x-coordinate should be set to 0.");
    }
}