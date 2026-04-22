package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

public class PDType1Font_getBoundingBox_Test {

    @Test
    void getBoundingBoxFirstCall() throws IOException {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

        // Method calls:
        BoundingBox result = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(result);
        // The expected bounding box values for Helvetica are [-166, -220, 1000, 905]
        Assertions.assertEquals(-166.0f, result.getLowerLeftX(), 0.001f);
        Assertions.assertEquals(-220.0f, result.getLowerLeftY(), 0.001f);
        Assertions.assertEquals(1000.0f, result.getUpperRightX(), 0.001f);
        Assertions.assertEquals(905.0f, result.getUpperRightY(), 0.001f);
    }

    @Test
    void getBoundingBoxSubsequentCall() throws IOException {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        BoundingBox firstResult = instance.getBoundingBox();

        // Method calls:
        BoundingBox secondResult = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}