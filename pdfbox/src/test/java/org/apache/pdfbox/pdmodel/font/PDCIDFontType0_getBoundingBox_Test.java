package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.fontbox.util.BoundingBox;

// Assuming COSDictionary and PDType0Font are in the classpath and accessible
// without explicit imports in this test file, as per the hard rule regarding imports.
// These classes are typically part of the pdfbox library itself.
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

class PDCIDFontType0_getBoundingBox_Test {

    @Test
    void getBoundingBox_firstCall_generatesAndCaches() throws Exception {
        // Setup: PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font)null);

        // Method calls:
        BoundingBox result = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(result);
        // Further assertions on the BoundingBox's specific values would require knowledge of
        // generateBoundingBox()'s behavior for a null-initialized font, which is not provided.
        // assertNotNull confirms that a BoundingBox object was successfully generated and returned.
    }

    @Test
    void getBoundingBox_subsequentCall_returnsCachedInstance() throws Exception {
        // Setup: PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font)null);

        // Method calls:
        BoundingBox firstResult = instance.getBoundingBox();
        BoundingBox secondResult = instance.getBoundingBox();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}