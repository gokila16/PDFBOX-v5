package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;

public class PDType3Font_getBoundingBox_Test {

    @Test
    void getBoundingBox_firstCallInitializesAndReturnsBoundingBox() throws Exception {
        // Setup:
        PDType3Font instance = new PDType3Font(new COSDictionary());

        // Method calls:
        BoundingBox result = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(result);
        // Assuming generateBoundingBox() returns a BoundingBox with default values (0,0,0,0) for a null COSDictionary.
        Assertions.assertEquals(0.0f, result.getLowerLeftX());
        Assertions.assertEquals(0.0f, result.getLowerLeftY());
        Assertions.assertEquals(0.0f, result.getUpperRightX());
        Assertions.assertEquals(0.0f, result.getUpperRightY());
    }

    @Test
    void getBoundingBox_subsequentCallsReturnCachedBoundingBox() throws Exception {
        // Setup:
        PDType3Font instance = new PDType3Font(new COSDictionary());

        // Method calls:
        BoundingBox firstResult = instance.getBoundingBox();
        BoundingBox secondResult = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}