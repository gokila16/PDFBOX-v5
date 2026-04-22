package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.BoundingBox;

public class PDType3Font_getBoundingBox_Test {

    @Test
    public void getBoundingBoxWhenFontBBoxIsNull() throws Exception {
        // Setup: PDType3Font instance = new PDType3Font((COSDictionary) null);
        PDType3Font instance = new PDType3Font((COSDictionary) null);

        // Method calls: BoundingBox result = instance.getBoundingBox();
        BoundingBox result = instance.getBoundingBox();

        // Assertions:
        // Assertions.assertNotNull(result);
        Assertions.assertNotNull(result);
    }

    @Test
    public void getBoundingBoxWhenFontBBoxIsAlreadySet() throws Exception {
        // Setup: PDType3Font instance = new PDType3Font((COSDictionary) null);
        PDType3Font instance = new PDType3Font((COSDictionary) null);

        // Method calls:
        // BoundingBox firstCallResult = instance.getBoundingBox();
        BoundingBox firstCallResult = instance.getBoundingBox();
        // BoundingBox secondCallResult = instance.getBoundingBox();
        BoundingBox secondCallResult = instance.getBoundingBox();

        // Assertions:
        // Assertions.assertNotNull(firstCallResult);
        Assertions.assertNotNull(firstCallResult);
        // Assertions.assertNotNull(secondCallResult);
        Assertions.assertNotNull(secondCallResult);
        // Assertions.assertSame(firstCallResult, secondCallResult);
        Assertions.assertSame(firstCallResult, secondCallResult);
    }
}