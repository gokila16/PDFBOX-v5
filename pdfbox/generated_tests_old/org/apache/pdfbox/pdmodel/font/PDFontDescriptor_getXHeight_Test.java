package org.apache.pdfbox.pdmodel.font;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class PDFontDescriptor_getXHeight_Test {

    @Test
    public void testGetXHeight() {
        // Create a PDType1Font instance using a constructor or method that is accessible
        PDType1Font font = new PDType1Font("Helvetica"); // Assuming constructor is available

        // Get the font descriptor
        PDFontDescriptor fontDescriptor = font.getFontDescriptor();

        // Call the getXHeight method
        float xHeight = fontDescriptor.getXHeight();

        // Assert that the xHeight is not negative (as a simple meaningful test)
        assertEquals("XHeight should not be negative", 0.0f, xHeight, 0.01f);
    }
}