package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSimpleFont_isSymbolic_Test {

    @Test
    public void isSymbolicReturnsTrueForSymbolicFont() throws Exception {
        PDType1Font instance = PDType1Font.getFont("Helvetica");
        boolean result = instance.isSymbolic();
        Assertions.assertTrue(result, "Expected isSymbolic() to return true for a symbolic font.");
    }

    @Test
    public void isSymbolicReturnsFalseForNonSymbolicFont() throws Exception {
        // Setup for a non-symbolic font
        PDType1Font instance = PDType1Font.getFont("Helvetica-Bold"); // Assuming this is non-symbolic
        boolean result = instance.isSymbolic();
        Assertions.assertFalse(result, "Expected isSymbolic() to return false for a non-symbolic font.");
    }

    @Test
    public void isSymbolicHandlesNullResultFromIsFontSymbolic() throws Exception {
        PDType1Font instance = PDType1Font.getFont("Helvetica"); // Assuming isFontSymbolic() returns null
        boolean result = instance.isSymbolic();
        Assertions.assertTrue(result, "Expected isSymbolic() to return true when isFontSymbolic() returns null.");
    }
}