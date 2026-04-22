package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDNamedDestination_getNamedDestination_Test {

    private PDNamedDestination pdNamedDestination;

    @BeforeEach
    void setUp() {
        pdNamedDestination = new PDNamedDestination();
    }

    @Test
    void testGetNamedDestinationWithString() {
        // Arrange
        String expectedDestinationName = "MyDestination";
        pdNamedDestination.setNamedDestination(expectedDestinationName); // Assuming this method accepts a String

        // Act
        String actualDestinationName = pdNamedDestination.getNamedDestination();

        // Assert
        assertEquals(expectedDestinationName, actualDestinationName, "The destination name should match the expected value.");
    }

    @Test
    void testGetNamedDestinationWithNull() {
        // Arrange
        pdNamedDestination.setNamedDestination(null); // Assuming this method can accept null

        // Act
        String actualDestinationName = pdNamedDestination.getNamedDestination();

        // Assert
        assertNull(actualDestinationName, "The destination name should be null when namedDestination is null.");
    }
}