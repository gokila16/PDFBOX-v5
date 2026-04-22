package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageFitHeightDestination_setFitBoundingBox_Test {

    private static final String TYPE_BOUNDED = "TYPE_BOUNDED";
    private static final String TYPE = "TYPE";

    @Test
    public void testSetFitBoundingBoxTrue() throws Exception {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        boolean fitBoundingBox = true;
        instance.setFitBoundingBox(fitBoundingBox);
        COSArray array = instance.getCOSArray(); // Corrected method call
        Assertions.assertEquals(TYPE_BOUNDED, array.getName(1));
    }

    @Test
    public void testSetFitBoundingBoxFalse() throws Exception {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        boolean fitBoundingBox = false;
        instance.setFitBoundingBox(fitBoundingBox);
        COSArray array = instance.getCOSArray(); // Corrected method call
        Assertions.assertEquals(TYPE, array.getName(1));
    }

    @Test
    public void testSetFitBoundingBoxWithNull() throws Exception {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFitBoundingBox((Boolean) null));
    }
}