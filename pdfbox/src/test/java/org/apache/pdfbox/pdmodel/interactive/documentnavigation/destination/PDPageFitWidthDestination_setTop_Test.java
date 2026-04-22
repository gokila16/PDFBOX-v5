package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;

public class PDPageFitWidthDestination_setTop_Test {

    @Test
    void setTopWithNegativeOne() throws Exception {
        // Setup: PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();

        // Assertions: assertDoesNotThrow(() -> instance.setTop(-1), "Method should not throw an exception when y is -1.");
        assertDoesNotThrow(() -> instance.setTop(-1), "Method should not throw an exception when y is -1.");
    }

    @Test
    void setTopWithNonNegativeValue() throws Exception {
        // Setup: PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();

        // Method calls: int y = 0; // Parameter construction as specified.
        int y = 0;

        // Assertions: assertDoesNotThrow(() -> instance.setTop(y), "Method should not throw an exception when y is non-negative.");
        assertDoesNotThrow(() -> instance.setTop(y), "Method should not throw an exception when y is non-negative.");
    }
}