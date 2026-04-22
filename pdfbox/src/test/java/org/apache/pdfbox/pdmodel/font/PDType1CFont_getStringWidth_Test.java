package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType1CFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDType1CFont_getStringWidth_Test {

    @Test
    void getStringWidth_cffFontIsNull_returnsZero() throws IOException {
        // Scenario: Verifies that when the internal `cffFont` is null, the method returns 0, as per the early exit condition.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        COSDictionary fontDictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(fontDictionary);
        String string = "test";
        // Method calls:
        float result = instance.getStringWidth(string);
        // Assertions:
        Assertions.assertEquals(0.0f, result);
    }

    @Test
    void getStringWidth_cffFontIsNull_emptyString_returnsZero() throws IOException {
        // Scenario: Verifies that when the internal `cffFont` is null and the input string is empty, the method returns 0.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        COSDictionary fontDictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(fontDictionary);
        String string = "";
        // Method calls:
        float result = instance.getStringWidth(string);
        // Assertions:
        Assertions.assertEquals(0.0f, result);
    }
}