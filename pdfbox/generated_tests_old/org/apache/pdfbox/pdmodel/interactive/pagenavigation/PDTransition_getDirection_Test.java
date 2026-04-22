package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDTransition_getDirection_Test {

    private PDTransition pdTransition;

    @BeforeEach
    void setUp() {
        // Create a new PDTransition object for testing
        pdTransition = new PDTransition();
    }

    @Test
    void testGetDirectionReturnsZeroWhenNoDirectionSet() {
        // Act
        COSBase direction = pdTransition.getDirection();

        // Assert
        assertEquals(COSInteger.ZERO, direction, "Expected direction to be COSInteger.ZERO when no direction is set.");
    }

    @Test
    void testGetDirectionReturnsSetDirection() {
        // Arrange
        COSInteger expectedDirection = COSInteger.get(1); // Use the static method to get COSInteger
        pdTransition.getCOSObject().setItem(COSName.DI, expectedDirection);

        // Act
        COSBase direction = pdTransition.getDirection();

        // Assert
        assertEquals(expectedDirection, direction, "Expected direction to match the set direction.");
    }

    @Test
    void testGetDirectionReturnsNoneWhenNoneSet() {
        // Arrange
        pdTransition.getCOSObject().setItem(COSName.DI, COSName.NONE);

        // Act
        COSBase direction = pdTransition.getDirection();

        // Assert
        assertEquals(COSName.NONE, direction, "Expected direction to be COSName.NONE when set.");
    }
}