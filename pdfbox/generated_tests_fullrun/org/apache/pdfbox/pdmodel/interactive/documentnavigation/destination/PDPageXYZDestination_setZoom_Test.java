package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageXYZDestination_setZoom_Test {

    @Test
    void setZoomWithNegativeOne() throws Exception {
        // Setup
        PDPageXYZDestination instance = new PDPageXYZDestination();
        float zoom = -1.0f;

        // Method calls
        instance.setZoom(zoom);

        // Assertions
        COSArray array = (COSArray) instance.getCOSObject();
        Assertions.assertNotNull(array);
        Assertions.assertEquals(5, array.size());
        Assertions.assertNull(array.get(4));
    }

    @Test
    void setZoomWithOtherValue() throws Exception {
        // Setup
        PDPageXYZDestination instance = new PDPageXYZDestination();
        float zoom = 0.0f;

        // Method calls
        instance.setZoom(zoom);

        // Assertions
        COSArray array = (COSArray) instance.getCOSObject();
        Assertions.assertNotNull(array);
        Assertions.assertEquals(5, array.size());
        COSBase cosBase = array.get(4);
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSFloat);
        COSFloat cosFloat = (COSFloat) cosBase;
        Assertions.assertEquals(0.0f, cosFloat.floatValue(), 0.001f);
    }
}