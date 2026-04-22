package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class PDSimpleFont_isSymbolic_Test {

    @Test
    void isSymbolicReturnsFalseForHelveticaOnFirstCall() throws Exception {
        // Setup:
        PDSimpleFont instance = PDType1Font.HELVETICA;

        // Method calls:
        boolean actualIsSymbolic = instance.isSymbolic();

        // Assertions:
        Assertions.assertFalse(actualIsSymbolic);
    }

    @Test
    void isSymbolicReturnsCachedValueForHelveticaOnSubsequentCalls() throws Exception {
        // Setup:
        PDSimpleFont instance = PDType1Font.HELVETICA;
        // First call to initialize and cache the value
        instance.isSymbolic();

        // Method calls:
        boolean actualIsSymbolic = instance.isSymbolic();

        // Assertions:
        Assertions.assertFalse(actualIsSymbolic);
    }
}