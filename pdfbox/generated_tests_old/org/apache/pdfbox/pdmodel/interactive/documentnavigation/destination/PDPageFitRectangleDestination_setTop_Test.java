package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPageFitRectangleDestination_setTop_Test {

    private PDPageFitRectangleDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageFitRectangleDestination();
    }

    @Test
    void testSetTopWithValidYCoordinate() {
        int expectedYCoordinate = 100;
        destination.setTop(expectedYCoordinate);
        
        // Assuming the array is accessible for testing purposes
        // This assertion checks if the y-coordinate is set correctly
        assertEquals(expectedYCoordinate, destination.array.getInt(5), "The top y-coordinate should be set to the provided value.");
    }

    @Test
    void testSetTopWithNegativeOne() {
        destination.setTop(-1);
        
        // This assertion checks if the value at index 5 is set to null when -1 is passed
        assertEquals(null, destination.array.get(5), "The top y-coordinate should be null when -1 is provided.");
    }
}