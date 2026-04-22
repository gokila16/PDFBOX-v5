package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPageFitRectangleDestination_setBottom_Test {

    private PDPageFitRectangleDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageFitRectangleDestination();
    }

    @Test
    void testSetBottomWithValidYCoordinate() {
        int expectedYCoordinate = 100;
        destination.setBottom(expectedYCoordinate);
        
        // Assuming there's a way to retrieve the value set at index 3
        int actualYCoordinate = destination.array.getInt(3);
        assertEquals(expectedYCoordinate, actualYCoordinate, "The bottom y-coordinate should be set correctly.");
    }

    @Test
    void testSetBottomWithNegativeOne() {
        destination.setBottom(-1);
        
        // Assuming there's a way to check if the value at index 3 is null
        Object actualValue = destination.array.get(3);
        assertEquals(null, actualValue, "The bottom y-coordinate should be null when -1 is passed.");
    }
}