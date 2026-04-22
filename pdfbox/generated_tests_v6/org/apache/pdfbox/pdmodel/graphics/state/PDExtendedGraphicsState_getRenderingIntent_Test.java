package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDExtendedGraphicsState_getRenderingIntent_Test {

    @Test
    public void getRenderingIntentReturnsRenderingIntentWhenRIIsPresent() throws Exception {
        COSDictionary dict = new COSDictionary();
        dict.setString("RI", "someRenderingIntentValue"); // Changed to setString
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        instance.setDict(dict); // This method needs to be defined in PDExtendedGraphicsState
        RenderingIntent result = instance.getRenderingIntent();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(RenderingIntent.fromString("someRenderingIntentValue"), result);
    }

    @Test
    public void getRenderingIntentReturnsNullWhenRIIsAbsent() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        instance.setDict(dict); // This method needs to be defined in PDExtendedGraphicsState
        RenderingIntent result = instance.getRenderingIntent();
        Assertions.assertNull(result);
    }

    @Test
    public void getRenderingIntentThrowsNullPointerExceptionWhenDictIsNull() throws Exception {
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getRenderingIntent());
    }
}