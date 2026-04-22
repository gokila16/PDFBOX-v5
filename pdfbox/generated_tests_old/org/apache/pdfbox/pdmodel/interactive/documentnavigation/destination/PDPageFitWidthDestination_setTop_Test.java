package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PDPageFitWidthDestination_setTop_Test {

    private PDPageFitWidthDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageFitWidthDestination();
    }

    @Test
    void testSetTopWithValidYCoordinate() {
        int validYCoordinate = 150;
        // Check that no exception is thrown when setting a valid Y coordinate
        assertDoesNotThrow(() -> destination.setTop(validYCoordinate), "Setting a valid Y coordinate should not throw an exception.");
    }

    @Test
    void testSetTopWithNegativeOne() {
        // Check that no exception is thrown when setting a negative Y coordinate
        assertDoesNotThrow(() -> destination.setTop(-1), "Setting a negative Y coordinate should not throw an exception.");
    }
}