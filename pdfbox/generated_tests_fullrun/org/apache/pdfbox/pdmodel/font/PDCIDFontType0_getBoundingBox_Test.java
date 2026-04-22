package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDCIDFontType0_getBoundingBox_Test {

    @Test
    void getBoundingBoxCachesResult() throws Exception {
        // Setup:
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);

        // Method calls:
        BoundingBox firstCallResult = instance.getBoundingBox();
        BoundingBox secondCallResult = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(firstCallResult);
        Assertions.assertInstanceOf(BoundingBox.class, firstCallResult);
        Assertions.assertTrue(firstCallResult.getLowerLeftX() <= firstCallResult.getUpperRightX());
        Assertions.assertTrue(firstCallResult.getLowerLeftY() <= firstCallResult.getUpperRightY());
        Assertions.assertSame(firstCallResult, secondCallResult);
    }
}