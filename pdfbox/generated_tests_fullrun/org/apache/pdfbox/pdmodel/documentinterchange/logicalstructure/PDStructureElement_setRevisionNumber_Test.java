package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;

public class PDStructureElement_setRevisionNumber_Test {

    @Test
    void setRevisionNumber_validPositiveNumber_setsValue() throws Exception {
        // Setup
        COSDictionary cosDictionary = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(cosDictionary);
        int revisionNumber = 5;

        // Method calls
        structureElement.setRevisionNumber(revisionNumber);

        // Assertions
        Assertions.assertEquals(5, cosDictionary.getInt(COSName.R));
    }

    @Test
    void setRevisionNumber_zero_setsValue() throws Exception {
        // Setup
        COSDictionary cosDictionary = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(cosDictionary);
        int revisionNumber = 0;

        // Method calls
        structureElement.setRevisionNumber(revisionNumber);

        // Assertions
        Assertions.assertEquals(0, cosDictionary.getInt(COSName.R));
    }

    @Test
    void setRevisionNumber_negativeNumber_throwsIllegalArgumentException() {
        // Setup
        COSDictionary cosDictionary = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(cosDictionary);
        int revisionNumber = -1;

        // Method calls
        Assertions.assertThrows(IllegalArgumentException.class, () -> structureElement.setRevisionNumber(revisionNumber));
        // The assertion is part of the assertThrows call, checking the exception type and message.
        // No further assertions needed as the method should not proceed past the throw.
    }
}