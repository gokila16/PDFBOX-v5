package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertTrue;

public class PDPageXYZDestination_setZoom_Test {

    @Test
    void setZoomToNegativeOne() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        float zoom = -1.0f;
        instance.setZoom(zoom);
        COSArray array = instance.getCOSArray();
        assertEquals(5, array.size());
        assertEquals(null, array.getObject(4));
    }

    @Test
    void setZoomToPositiveValue() throws Exception {
        PDPageXYZDestination instance = new PDPageXYZDestination();
        float zoom = 100.0f;
        instance.setZoom(zoom);
        COSArray array = instance.getCOSArray();
        assertEquals(5, array.size());
        assertNotNull(array.getObject(4));
        assertTrue(array.getObject(4) instanceof COSFloat);
        assertEquals(new COSFloat(100.0f), array.getObject(4));
    }
}