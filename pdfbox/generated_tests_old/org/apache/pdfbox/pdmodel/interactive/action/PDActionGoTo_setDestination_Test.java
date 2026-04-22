package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDActionGoTo_setDestination_Test {

    @Test
    void testSetDestination_ValidDestination_SetsDestinationCorrectly() {
        // Arrange
        PDActionGoTo actionGoTo = new PDActionGoTo();
        PDPageDestination destination = new PDPageDestination();
        COSDictionary pageDictionary = new COSDictionary();
        destination.setCOSObject(pageDictionary); // Set a valid page dictionary

        // Act
        actionGoTo.setDestination(destination); // Using PDDestination directly

        // Assert
        assertEquals(destination, actionGoTo.getDestination(), 
                     "The destination should be set to the valid page destination.");
    }

    @Test
    void testSetDestination_InvalidDestination_ThrowsIllegalArgumentException() {
        // Arrange
        PDActionGoTo actionGoTo = new PDActionGoTo();
        PDDestination invalidDestination = new PDDestination() {
            // This is a mock implementation that does not represent a valid destination
        };

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> actionGoTo.setDestination(invalidDestination)); // Using invalid PDDestination
        
        assertEquals("Destination of a GoTo action must be a page dictionary object", 
                     exception.getMessage(), 
                     "Expected an IllegalArgumentException with a specific message.");
    }
}