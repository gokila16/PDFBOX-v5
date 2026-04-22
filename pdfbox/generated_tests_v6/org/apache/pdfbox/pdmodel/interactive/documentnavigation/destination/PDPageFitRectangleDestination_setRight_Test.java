package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDPageFitRectangleDestination_setRight_Test {

    private PDPageFitRectangleDestination instance;
    private COSArray array;

    @BeforeEach
    public void setUp() {
        instance = new PDPageFitRectangleDestination();
        array = new COSArray();
    }

    @Test
    public void setRightWithValidX() throws Exception {
        instance.setRight(5);
        assertEquals(5, array.getInt(4));
    }

    @Test
    public void setRightWithNegativeOne() throws Exception {
        instance.setRight(-1);
        assertNull(array.get(4));
    }

    @Test
    public void setRightWithZero() throws Exception {
        instance.setRight(0);
        assertEquals(0, array.getInt(4));
    }
}