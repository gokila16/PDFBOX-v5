package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDPageFitWidthDestination_setFitBoundingBox_Test {

    private static final String TYPE_BOUNDED = "TYPE_BOUNDED";
    private static final String TYPE = "TYPE";

    @Test
    public void testSetFitBoundingBoxTrue() throws Exception {
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        boolean fitBoundingBox = true;
        instance.setFitBoundingBox(fitBoundingBox);
        COSArray array = instance.getCOSArray(); // Corrected method call
        assertEquals(TYPE_BOUNDED, array.getName(1));
    }

    @Test
    public void testSetFitBoundingBoxFalse() throws Exception {
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        boolean fitBoundingBox = false;
        instance.setFitBoundingBox(fitBoundingBox);
        COSArray array = instance.getCOSArray(); // Corrected method call
        assertEquals(TYPE, array.getName(1));
    }

    @Test
    public void testSetFitBoundingBoxWithNull() throws Exception {
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        assertThrows(NullPointerException.class, () -> instance.setFitBoundingBox((Boolean) null));
    }
}