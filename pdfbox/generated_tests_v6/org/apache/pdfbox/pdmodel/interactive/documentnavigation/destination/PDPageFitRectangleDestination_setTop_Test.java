package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDPageFitRectangleDestination_setTop_Test {

    @Test
    public void setTopWithValidY() throws Exception {
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int y = 10;
        instance.setTop(y);
        assertEquals(10, instance.array.getInt(5));
    }

    @Test
    public void setTopWithNegativeOne() throws Exception {
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int y = -1;
        instance.setTop(y);
        assertNull(instance.array.get(5));
    }

    @Test
    public void setTopWithZero() throws Exception {
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int y = 0;
        instance.setTop(y);
        assertEquals(0, instance.array.getInt(5));
    }
}