package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShading_setBBox_Test {

    @Test
    public void testSetBBoxHappyPath() throws Exception {
        PDShading instance = new PDShadingColor(); // Corrected line
        PDRectangle newBBox = new PDRectangle();
        instance.setBBox(newBBox);
        Assertions.assertNotNull(instance.getBBox());
    }

    @Test
    public void testSetBBoxNull() throws Exception {
        PDShading instance = new PDShadingColor(); // Corrected line
        Assertions.assertThrows(NullPointerException.class, () -> instance.setBBox(null));
    }

    @Test
    public void testSetBBoxEdgeCase() throws Exception {
        PDShading instance = new PDShadingColor(); // Corrected line
        PDRectangle newBBox = new PDRectangle(0, 0, 100, 100);
        instance.setBBox(newBBox);
        Assertions.assertEquals(newBBox, instance.getBBox());
    }
}