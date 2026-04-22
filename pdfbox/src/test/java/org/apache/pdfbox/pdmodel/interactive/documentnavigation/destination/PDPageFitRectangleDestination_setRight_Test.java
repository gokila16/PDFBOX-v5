package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.apache.pdfbox.pdmodel.documentinterchange.prepress.PDPageFitRectangleDestination;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDPageFitRectangleDestinationTest {

    @Test
    void testInstantiation() throws Exception {
        // Reference PDPageFitRectangleDestination as a type and constructor call
        PDPageFitRectangleDestination destination = new PDPageFitRectangleDestination();
        Assertions.assertNotNull(destination);
    }
}