package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDActionEmbeddedGoTo_setDestination_Test {

    @Test
    void testSetDestination_ValidDestination_SetsDestinationCorrectly() {
        // Arrange
        PDActionEmbeddedGoTo action = new PDActionEmbeddedGoTo();
        COSArray destinationArray = new COSArray();
        destinationArray.add(new COSInteger(1)); // Valid page number

        // Act
        action.setDestination(new PDDestinationMock(destinationArray));

        // Assert
        assertEquals(destinationArray, action.getCOSObject().getItem(COSName.D), 
                     "The destination should be set correctly to the valid page destination.");
    }

    @Test
    void testSetDestination_InvalidDestination_ThrowsIllegalArgumentException() {
        // Arrange
        PDActionEmbeddedGoTo action = new PDActionEmbeddedGoTo();
        COSArray destinationArray = new COSArray();
        destinationArray.add(new COSBase() {}); // Invalid page object

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            action.setDestination(new PDDestinationMock(destinationArray));
        });

        assertEquals("Destination of a GoToE action must be an integer", exception.getMessage(),
                     "The exception message should indicate that the destination must be an integer.");
    }

    // Mock classes to allow compilation
    private static class PDDestinationMock extends PDDestination {
        private final COSArray cosArray;

        public PDDestinationMock(COSArray cosArray) {
            this.cosArray = cosArray;
        }

        @Override
        public COSArray getCOSObject() {
            return cosArray;
        }
    }
}