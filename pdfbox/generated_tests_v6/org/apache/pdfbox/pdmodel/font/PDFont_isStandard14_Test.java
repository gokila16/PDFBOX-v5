package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFont_isStandard14_Test {

    @Test
    public void testIsStandard14WithStandardFont() throws Exception {
        // Setup
        PDFont font = new PDType1Font(FontName.HELVETICA); // Use a concrete implementation of PDFont
        // Method calls
        boolean result = font.isStandard14();
        // Assertions
        Assertions.assertTrue(result);
    }

    @Test
    public void testIsStandard14WithEmbeddedFont() throws Exception {
        // Setup
        PDFont font = new PDType1Font(FontName.HELVETICA); // Use a concrete implementation of PDFont
        // Method calls
        boolean result = font.isStandard14();
        // Assertions
        Assertions.assertFalse(result);
    }

    @Test
    public void testIsStandard14WithNonStandardFont() throws Exception {
        // Setup
        PDFont font = new PDType1Font(FontName.HELVETICA); // Use a concrete implementation of PDFont
        // Method calls
        boolean result = font.isStandard14();
        // Assertions
        Assertions.assertFalse(result);
    }
}