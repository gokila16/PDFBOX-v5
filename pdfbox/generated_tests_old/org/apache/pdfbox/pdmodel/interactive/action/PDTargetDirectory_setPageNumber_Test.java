package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PDTargetDirectory_setPageNumber_Test {

    private PDTargetDirectory targetDirectory;
    private COSDictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new COSDictionary();
        targetDirectory = new PDTargetDirectory(dictionary);
    }

    @Test
    void testSetPageNumber_ValidPageNumber() {
        int validPageNumber = 2;

        targetDirectory.setPageNumber(validPageNumber);

        // Assert that the page number is set correctly in the dictionary
        assertEquals(validPageNumber, dictionary.getInt(COSName.P));
    }

    @Test
    void testSetPageNumber_NegativePageNumber() {
        int negativePageNumber = -1;

        targetDirectory.setPageNumber(negativePageNumber);

        // Assert that the page number entry is removed from the dictionary
        assertFalse(dictionary.containsKey(COSName.P));
    }

    @Test
    void testSetPageNumber_ZeroPageNumber() {
        int zeroPageNumber = 0;

        targetDirectory.setPageNumber(zeroPageNumber);

        // Assert that the page number is set to zero in the dictionary
        assertEquals(zeroPageNumber, dictionary.getInt(COSName.P));
    }
}