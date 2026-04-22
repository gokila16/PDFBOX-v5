package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.RenderingIntent;

public class PDExtendedGraphicsState_getRenderingIntent_Test {

    @Test
    public void getRenderingIntent_riPresentAndValid() throws Exception {
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = instance.getCOSObject();
        dict.setName(COSName.RI, "AbsoluteColorimetric");

        // Method calls:
        RenderingIntent result = instance.getRenderingIntent();

        // Assertions:
        Assertions.assertEquals(RenderingIntent.fromString("AbsoluteColorimetric"), result);
    }

    @Test
    public void getRenderingIntent_riNotPresent() throws Exception {
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();

        // Method calls:
        RenderingIntent result = instance.getRenderingIntent();

        // Assertions:
        Assertions.assertNull(result);
    }
}