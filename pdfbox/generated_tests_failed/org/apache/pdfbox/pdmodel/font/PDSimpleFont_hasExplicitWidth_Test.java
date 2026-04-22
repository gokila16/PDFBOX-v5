package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.fontbox.FontBoxFont;
import org.apache.pdfbox.cos.COSFloat; // Added import for COSFloat

public class PDSimpleFont_hasExplicitWidth_Test {

    @Test
    void hasExplicitWidth_widthsPresentAndCodeInRange() throws IOException {
        // Scenario: Verifies that hasExplicitWidth returns true when COSName.WIDTHS is present in the dictionary and the code is within the valid range.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        COSDictionary fontDictionary = new COSDictionary();
        // The COSArray for WIDTHS needs to be present and populated for getWidths().size() to return a non-zero value.
        COSArray widthsArray = new COSArray();
        widthsArray.add(new COSFloat(100f)); // Add dummy width
        widthsArray.add(new COSFloat(200f)); // Add dummy width
        fontDictionary.setItem(COSName.WIDTHS, widthsArray);
        fontDictionary.setInt(COSName.FIRST_CHAR, 32);
        PDSimpleFont instance = new PDSimpleFont(fontDictionary) {
            @Override
            public FontBoxFont getFontBoxFont() throws IOException { // Changed access modifier from protected to public
                // This abstract method must be implemented by the anonymous subclass.
                // It is not called by hasExplicitWidth, so returning null is sufficient for compilation.
                return null;
            }

            @Override
            public boolean hasGlyph(String name) { // Added implementation for abstract method hasGlyph
                return false;
            }
            // Removed getWidths() override because it's a final method in PDFont
        };
        int code = 32;
        // Method calls:
        boolean result = instance.hasExplicitWidth(code);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void hasExplicitWidth_widthsPresentAndCodeBelowRange() throws IOException {
        // Scenario: Verifies that hasExplicitWidth returns false when COSName.WIDTHS is present but the code is less than firstChar.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        COSDictionary fontDictionary = new COSDictionary();
        // The COSArray for WIDTHS needs to be present and populated for getWidths().size() to return a non-zero value.
        COSArray widthsArray = new COSArray();
        widthsArray.add(new COSFloat(100f)); // Add dummy width
        widthsArray.add(new COSFloat(200f)); // Add dummy width
        fontDictionary.setItem(COSName.WIDTHS, widthsArray);
        fontDictionary.setInt(COSName.FIRST_CHAR, 32);
        PDSimpleFont instance = new PDSimpleFont(fontDictionary) {
            @Override
            public FontBoxFont getFontBoxFont() throws IOException { // Changed access modifier from protected to public
                // This abstract method must be implemented by the anonymous subclass.
                // It is not called by hasExplicitWidth, so returning null is sufficient for compilation.
                return null;
            }

            @Override
            public boolean hasGlyph(String name) { // Added implementation for abstract method hasGlyph
                return false;
            }
            // Removed getWidths() override because it's a final method in PDFont
        };
        int code = 31;
        // Method calls:
        boolean result = instance.hasExplicitWidth(code);
        // Assertions:
        Assertions.assertFalse(result);
    }
}