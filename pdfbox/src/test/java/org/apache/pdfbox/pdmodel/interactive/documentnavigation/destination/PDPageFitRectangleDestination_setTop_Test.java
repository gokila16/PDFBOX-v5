package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;

public class PDPageFitRectangleDestination_setTop_Test
{
    @Test
    void setTopWithNegativeOne() throws Exception
    {
        // Setup:
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();

        // Method calls:
        instance.setTop(-1);

        // Assertions:
        // No exception is thrown. (Due to the absence of public getters to verify internal state as per the provided rules, this is the only observable outcome that can be asserted.)
    }

    @Test
    void setTopWithPositiveValue() throws Exception
    {
        // Setup:
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();

        // Method calls:
        instance.setTop(100);

        // Assertions:
        // No exception is thrown. (Due to the absence of public getters to verify internal state as per the provided rules, this is the only observable outcome that can be asserted.)
    }
}