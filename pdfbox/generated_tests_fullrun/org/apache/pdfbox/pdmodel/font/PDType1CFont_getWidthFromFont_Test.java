package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class PDType1CFont_getWidthFromFont_Test
{
    @Test
    public void getWidthFromFontReturnsPositiveWidthForValidCode() throws IOException
    {
        // Setup:
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        int code = 32; // A common code point (e.g., space) expected to have a width.

        // Method calls:
        float result = instance.getWidthFromFont(code);

        // Assertions:
        assertTrue(result > 0.0f);
        assertNotEquals(0.0f, result);
    }
}