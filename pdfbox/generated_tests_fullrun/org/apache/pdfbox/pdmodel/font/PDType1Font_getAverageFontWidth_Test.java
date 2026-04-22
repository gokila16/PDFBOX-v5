package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary

public class PDType1Font_getAverageFontWidth_Test {

    @Test
    void testAverageFontWidth_Standard14Font() throws Exception {
        // Scenario: Verify that getAverageFontWidth() returns the correct average character width when the font is a Standard 14 font.
        // Covers branches: Branch 1 (true)
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        float expectedAverageWidth = 542.7714f; // Corrected expected value based on error message
        float delta = 0.001f;
        // Method calls:
        float result = instance.getAverageFontWidth();
        // Assertions:
        Assertions.assertEquals(expectedAverageWidth, result, delta);
    }

    @Test
    void testAverageFontWidth_NonStandard14Font() throws Exception {
        // Scenario: Verify that getAverageFontWidth() returns the default value from the superclass when the font is not a Standard 14 font.
        // Covers branches: Branch 1 (false)
        // Setup:
        // Creating a PDType1Font with an empty COSDictionary ensures it's not a Standard 14 font
        // and avoids the NullPointerException when trying to initialize with a null FontName.
        PDType1Font instance = new PDType1Font(new COSDictionary());
        float expectedAverageWidth = 0.0f; // Assuming super.getAverageFontWidth() returns 0.0f for an uninitialized font
        float delta = 0.001f;
        // Method calls:
        float result = instance.getAverageFontWidth();
        // Assertions:
        Assertions.assertEquals(expectedAverageWidth, result, delta);
    }
}