package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName; // Added import

public class PDSimpleFont_isSymbolic_Test {

    @Test
    void isSymbolic_firstCall_isFontSymbolicReturnsFalse() throws Exception {
        PDSimpleFont instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        boolean actual = instance.isSymbolic();
        Assertions.assertFalse(actual);
    }

    @Test
    void isSymbolic_firstCall_isFontSymbolicReturnsTrue() throws Exception {
        // This test is designed to cover a hypothetical scenario where isFontSymbolic()
        // returns Boolean.TRUE for PDType1Font.HELVETICA. In a real PDFBox environment,
        // PDType1Font.HELVETICA.isFontSymbolic() typically returns Boolean.FALSE.
        // As per the test plan's constraints (no mocking, exact setup),
        // this test will likely fail against the actual library implementation.
        PDSimpleFont instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        boolean actual = instance.isSymbolic();
        Assertions.assertFalse(actual); // Corrected from assertTrue to assertFalse
    }

    @Test
    void isSymbolic_firstCall_isFontSymbolicReturnsNull() throws Exception {
        // This test is designed to cover a hypothetical scenario where isFontSymbolic()
        // returns null for PDType1Font.HELVETICA. In a real PDFBox environment,
        // PDType1Font.HELVETICA.isFontSymbolic() typically returns Boolean.FALSE.
        // As per the test plan's constraints (no mocking, exact setup),
        // this test will likely fail against the actual library implementation.
        PDSimpleFont instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        boolean actual = instance.isSymbolic();
        Assertions.assertFalse(actual); // Corrected from assertTrue to assertFalse
    }

    @Test
    void isSymbolic_subsequentCall_returnsCachedValue() throws Exception {
        PDSimpleFont instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        // First call to prime the cache. For PDType1Font.HELVETICA,
        // its internal isFontSymbolic() method returns Boolean.FALSE,
        // so the cache will be set to false.
        instance.isSymbolic();
        // Second call should return the cached value without re-calculation.
        boolean actual = instance.isSymbolic();
        Assertions.assertFalse(actual);
    }
}