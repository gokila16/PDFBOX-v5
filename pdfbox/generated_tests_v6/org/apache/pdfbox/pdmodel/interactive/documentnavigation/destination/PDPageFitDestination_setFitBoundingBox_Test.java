package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDPageFitDestination_setFitBoundingBox_Test {

    private PDPageFitDestination instance;
    private COSArray array;
    private static final String TYPE_BOUNDED = "TYPE_BOUNDED";
    private static final String TYPE = "TYPE";

    @BeforeEach
    public void setUp() {
        instance = new PDPageFitDestination();
        array = new COSArray();
        instance.setArray(array);
    }

    @Test
    public void testSetFitBoundingBoxTrue() throws Exception {
        boolean fitBoundingBox = true;
        instance.setFitBoundingBox(fitBoundingBox);
        assertEquals(TYPE_BOUNDED, array.getName(1));
    }

    @Test
    public void testSetFitBoundingBoxFalse() throws Exception {
        boolean fitBoundingBox = false;
        instance.setFitBoundingBox(fitBoundingBox);
        assertEquals(TYPE, array.getName(1));
    }

    @Test
    public void testSetFitBoundingBoxNoChange() throws Exception {
        boolean fitBoundingBox = false;
        instance.setFitBoundingBox(fitBoundingBox);
        instance.setFitBoundingBox(fitBoundingBox);
        assertEquals(TYPE, array.getName(1));
    }
}