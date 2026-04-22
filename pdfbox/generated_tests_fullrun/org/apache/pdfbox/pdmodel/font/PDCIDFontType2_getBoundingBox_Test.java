package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDCIDFontType2_getBoundingBox_Test {

    @Test
    void getBoundingBox_firstCallGeneratesAndReturnsBoundingBox() throws IOException {
        // Setup:
        // The previous test failed because passing null for COSDictionary caused a NullPointerException
        // in the PDCIDFont superclass constructor when trying to access properties from the dictionary.
        // A new, empty COSDictionary is provided to prevent this.
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);

        // Method calls:
        BoundingBox result = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof BoundingBox);
    }

    @Test
    void getBoundingBox_subsequentCallsReturnCachedBoundingBox() throws IOException {
        // Setup:
        // The previous test failed because passing null for COSDictionary caused a NullPointerException
        // in the PDCIDFont superclass constructor when trying to access properties from the dictionary.
        // A new, empty COSDictionary is provided to prevent this.
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);

        // Method calls:
        BoundingBox firstResult = instance.getBoundingBox();
        BoundingBox secondResult = instance.getBoundingBox();

        // Assertions:
        Assertions.assertSame(firstResult, secondResult);
    }
}