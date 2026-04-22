package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDStructureElement_setRevisionNumber_Test {

    private PDStructureElement pdStructureElement;

    @BeforeEach
    void setUp() {
        // Create a new COSDictionary instance
        COSDictionary cosDictionary = new COSDictionary();
        pdStructureElement = new PDStructureElement(cosDictionary);
    }

    @Test
    void testSetRevisionNumber_ValidRevisionNumber_SetsCorrectValue() {
        // Arrange
        int validRevisionNumber = 5;

        // Act
        pdStructureElement.setRevisionNumber(validRevisionNumber);

        // Assert
        assertEquals(validRevisionNumber, pdStructureElement.getCOSObject().getInt(COSName.R));
    }

    @Test
    void testSetRevisionNumber_NegativeRevisionNumber_ThrowsIllegalArgumentException() {
        // Arrange
        int negativeRevisionNumber = -1;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdStructureElement.setRevisionNumber(negativeRevisionNumber);
        });

        assertEquals("The revision number shall be > -1", exception.getMessage());
    }
}