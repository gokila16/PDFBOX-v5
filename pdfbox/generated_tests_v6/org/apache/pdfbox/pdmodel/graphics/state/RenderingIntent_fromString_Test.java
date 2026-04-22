package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class RenderingIntent_fromString_Test {

    @Test
    public void testFromStringValidValue() throws Exception {
        RenderingIntent result = RenderingIntent.fromString("RelativeColorimetric");
        Assertions.assertEquals(RenderingIntent.RELATIVE_COLORIMETRIC, result);
    }

    @Test
    public void testFromStringUnknownValue() throws Exception {
        RenderingIntent result = RenderingIntent.fromString("UnknownIntent");
        Assertions.assertEquals(RenderingIntent.RELATIVE_COLORIMETRIC, result);
    }

    @Test
    public void testFromStringNullValue() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> RenderingIntent.fromString((String) null));
    }
}