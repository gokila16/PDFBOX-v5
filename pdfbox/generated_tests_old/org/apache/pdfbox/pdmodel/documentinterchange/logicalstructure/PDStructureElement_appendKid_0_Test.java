package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PDStructureElement_appendKid_0_Test {

    @Test
    void testAppendKidWithValidMcid() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        PDStructureElement pdStructureElement = new PDStructureElement(cosDictionary);
        int validMcid = 5;

        // Act
        pdStructureElement.appendKid(validMcid);

        // Assert
        // Check if the kid was appended correctly
        assertTrue(pdStructureElement.getKids().contains(COSInteger.get(validMcid)), 
                   "The kid with the specified MCID should be appended.");
    }

    @Test
    void testAppendKidWithNegativeMcidThrowsException() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        PDStructureElement pdStructureElement = new PDStructureElement(cosDictionary);
        int negativeMcid = -1;

        // Act & Assert
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, 
            () -> pdStructureElement.appendKid(negativeMcid), 
            "Expected appendKid to throw an IllegalArgumentException for negative MCID");

        assertEquals("MCID should not be negative", thrown.getMessage());
    }
}