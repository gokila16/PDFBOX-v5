package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1Font_getBoundingBox_Test
{
    @Test
    public void getBoundingBoxInitialCallInitializesAndReturnsBoundingBox() throws IOException
    {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

        // Method calls:
        BoundingBox result = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.getLowerLeftX() < result.getUpperRightX());
        Assertions.assertTrue(result.getLowerLeftY() < result.getUpperRightY());
    }

    @Test
    public void getBoundingBoxSubsequentCallReturnsCachedBoundingBox() throws IOException
    {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        BoundingBox firstCallResult = instance.getBoundingBox();

        // Method calls:
        BoundingBox secondCallResult = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(firstCallResult);
        Assertions.assertSame(firstCallResult, secondCallResult);
    }
}