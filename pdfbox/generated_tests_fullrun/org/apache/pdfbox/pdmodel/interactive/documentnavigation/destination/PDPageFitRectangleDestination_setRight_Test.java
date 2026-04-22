package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSArray;

public class PDPageFitRectangleDestination_setRight_Test {

    @Test
    void setRightWithNegativeOne() throws Exception {
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int x = -1;
        instance.setRight(x);
        assertEquals(Integer.valueOf(-1), instance.getRight());
    }

    @Test
    void setRightWithPositiveValue() throws Exception {
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int x = 100;
        instance.setRight(x);
        assertEquals(Float.valueOf(100), instance.getRight());
    }
}