package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;

public class PDPageFitHeightDestination_setLeft_Test
{
    @Test
    void setLeftWithNegativeOne() throws Exception
    {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        int x = -1;
        instance.setLeft(x);
        Assertions.assertEquals(-1, instance.getLeft());
    }

    @Test
    void setLeftWithZero() throws Exception
    {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        int x = 0;
        instance.setLeft(x);
        Assertions.assertEquals(0, instance.getLeft());
    }
}