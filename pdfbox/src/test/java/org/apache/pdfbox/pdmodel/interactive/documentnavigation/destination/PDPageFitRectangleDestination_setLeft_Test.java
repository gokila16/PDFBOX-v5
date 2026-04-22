package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;

public class PDPageFitRectangleDestination_setLeft_Test {

    @Test
    void setLeftWithNegativeOne() throws Exception {
        // Setup: PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();

        // Assertions: Assertions.assertDoesNotThrow(() -> instance.setLeft(-1));
        Assertions.assertDoesNotThrow(() -> instance.setLeft(-1));
    }

    @Test
    void setLeftWithNonNegativeValue() throws Exception {
        // Setup: PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();

        // Assertions: Assertions.assertDoesNotThrow(() -> instance.setLeft(0));
        Assertions.assertDoesNotThrow(() -> instance.setLeft(0));
    }
}