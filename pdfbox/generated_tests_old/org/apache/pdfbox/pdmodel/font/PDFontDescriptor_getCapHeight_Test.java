package org.apache.pdfbox.pdmodel.font;

import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class PDFontDescriptor_getCapHeight_Test {

    @Test
    public void testGetCapHeight() {
        // Create a PDType1Font instance
        PDType1Font font = PDType1Font.HELVETICA; // Using a standard font for testing
        PDFontDescriptor descriptor = font.getFontDescriptor();

        // Get the cap height
        float capHeight = descriptor.getCapHeight();

        // Check that the cap height is a valid value (greater than 0)
        assertTrue("Cap height should be greater than 0", capHeight > 0);
    }
}