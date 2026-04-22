package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageFitWidthDestination_setTop_Test {

    @Test
    public void testSetTopWithValidY() throws Exception {
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        int y = 100;
        instance.setTop(y);
        Assertions.assertEquals(100, instance.array.getInt(2));
    }

    @Test
    public void testSetTopWithNegativeOne() throws Exception {
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        int y = -1;
        instance.setTop(y);
        Assertions.assertNull(instance.array.get(2));
    }

    @Test
    public void testSetTopWithNull() throws Exception {
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setTop((Integer) null));
    }
}