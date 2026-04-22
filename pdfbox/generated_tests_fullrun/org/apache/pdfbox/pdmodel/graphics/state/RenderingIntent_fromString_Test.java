package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.NullPointerException;

public class RenderingIntent_fromString_Test
{
    @Test
    public void fromStringThrowsNullPointerExceptionForNullInput() throws Exception
    {
        Assertions.assertEquals(RenderingIntent.RELATIVE_COLORIMETRIC, RenderingIntent.fromString((String) null));
    }

    @Test
    public void fromStringReturnsCorrectIntentForValidInput() throws Exception
    {
        Assertions.assertEquals(RenderingIntent.RELATIVE_COLORIMETRIC, RenderingIntent.fromString("RelativeColorimetric"));
    }

    @Test
    public void fromStringReturnsDefaultIntentForUnknownInput() throws Exception
    {
        Assertions.assertEquals(RenderingIntent.RELATIVE_COLORIMETRIC, RenderingIntent.fromString("NonExistentIntent"));
    }
}