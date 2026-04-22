package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPageDestination_getPageNumber_Test {

    @Test
    void getPageNumber_emptyArray() throws Exception {
        // Setup
        PDPageDestination instance = new PDPageFitDestination();

        // Method calls
        int actualPageNumber = instance.getPageNumber();

        // Assertions
        assertEquals(-1, actualPageNumber);
    }

    @Test
    void getPageNumber_withCOSNumber() throws Exception {
        // Setup
        PDPageDestination instance = new PDPageFitDestination();
        instance.setPageNumber(10);

        // Method calls
        int actualPageNumber = instance.getPageNumber();

        // Assertions
        assertEquals(10, actualPageNumber);
    }

    @Test
    void getPageNumber_withNonCOSNumber() throws Exception {
        // Setup
        PDPageDestination instance = new PDPageFitDestination();
        COSDictionary cosDictionary = new COSDictionary();
        PDPage pdPage = new PDPage(cosDictionary);
        instance.setPage(pdPage);

        // Method calls
        int actualPageNumber = instance.getPageNumber();

        // Assertions
        assertEquals(-1, actualPageNumber);
    }
}