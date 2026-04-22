package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDPageXYZDestination_setLeft_Test {

    @Test
    public void setLeftWithValidCoordinate() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        int x = 10;
        instance.setLeft(x);
        assertEquals(10, instance.array.getInt(2));
    }

    @Test
    public void setLeftWithNegativeOne() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        int x = -1;
        instance.setLeft(x);
        assertNull(instance.array.get(2));
    }

    @Test
    public void setLeftWithZero() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        int x = 0;
        instance.setLeft(x);
        assertEquals(0, instance.array.getInt(2));
    }
}