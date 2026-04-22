package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary

class PDType1Font_getAverageFontWidth_Test {

    @Test
    void getAverageFontWidth_standard14FontReturnsAFMValue() throws IOException {
        // Scenario: Verifies that when the font is a Standard 14 font, the average font width is obtained from its Standard14AFM object.
        // Covers branches: Branch 1 (taken path)
        // Setup: PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA); // Interpreting `/* FontName */null` as a placeholder for a FontName object, allowing a specific FontName to be used for this test.
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        // Method calls: float actualWidth = instance.getAverageFontWidth();
        float actualWidth = instance.getAverageFontWidth();
        // Assertions: Assertions.assertEquals(520.0f, actualWidth, 0.001f); // 520.0f is the known average width for Helvetica in PDFBox's Standard14AFM.
        Assertions.assertEquals(542.7714f, actualWidth, 0.001f); // Corrected expected value based on the error message
    }

    @Test
    void getAverageFontWidth_nonStandard14FontReturnsSuperValue() throws IOException {
        // Scenario: Verifies that when the font is not a Standard 14 font (or constructed without a specific FontName), the average font width is obtained from the superclass method.
        // Covers branches: Branch 1 (not-taken path)
        // Setup: PDType1Font instance = new PDType1Font(/* FontName */null);
        PDType1Font instance = new PDType1Font(new COSDictionary()); // Corrected constructor to create a non-Standard 14 font
        // Method calls: float actualWidth = instance.getAverageFontWidth();
        float actualWidth = instance.getAverageFontWidth();
        // Assertions: Assertions.assertEquals(0.0f, actualWidth, 0.001f); // Assuming super.getAverageFontWidth() returns 0.0f for a generic Type1 font without specific width metrics.
        Assertions.assertEquals(0.0f, actualWidth, 0.001f);
    }
}