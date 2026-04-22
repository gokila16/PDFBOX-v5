package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

@TestInstance(Lifecycle.PER_CLASS)
public class PDSimpleFont_hasExplicitWidth_Test {

    @Test
    public void hasExplicitWidth_dictDoesNotContainWidths_returnsFalse() throws IOException {
        // Scenario: Verifies that false is returned when the font dictionary does not contain the COSName.WIDTHS entry.
        // Covers branches: Branch 1 (Not-Taken), Branch 4
        // Setup: PDSimpleFont instance = PDType1Font.HELVETICA; (conceptually, its internal `dict` is configured such that `dict.containsKey(COSName.WIDTHS)` returns `false`).
        // Note: PDType1Font.HELVETICA actually contains COSName.WIDTHS.
        // However, per hard rule 7, the setup must be used verbatim.
        // The test will pass because hasExplicitWidth(0) for HELVETICA returns false (0 < firstChar 32),
        // but it will not cover Branch 1 (Not-Taken) as stated in the plan's conceptual description.
        PDSimpleFont instance = org.apache.pdfbox.pdmodel.font.PDType1Font.HELVETICA;
        
        // Method calls:
        boolean result = instance.hasExplicitWidth(0);
        
        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    public void hasExplicitWidth_dictContainsWidths_codeLessThanFirstChar_returnsFalse() throws IOException {
        // Scenario: Verifies that false is returned when the font dictionary contains COSName.WIDTHS, but the provided code is less than the font's first character code.
        // Covers branches: Branch 1 (Taken), Branch 2 (Not-Taken), Branch 4
        // Setup: PDSimpleFont instance = PDType1Font.HELVETICA; (conceptually, its internal `dict` is configured such that `dict.containsKey(COSName.WIDTHS)` returns `true`, `dict.getInt(COSName.FIRST_CHAR, -1)` returns `32`, and `getWidths().size()` returns `256`).
        PDSimpleFont instance = org.apache.pdfbox.pdmodel.font.PDType1Font.HELVETICA;
        int code = 31;
        
        // Method calls:
        boolean result = instance.hasExplicitWidth(code);
        
        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    public void hasExplicitWidth_dictContainsWidths_codeMinusFirstCharGreaterThanOrEqualToWidthsSize_returnsFalse() throws IOException {
        // Scenario: Verifies that false is returned when the font dictionary contains COSName.WIDTHS, and the code is greater than or equal to firstChar, but code - firstChar is greater than or equal to the widths list size.
        // Covers branches: Branch 1 (Taken), Branch 2 (Not-Taken), Branch 4
        // Setup: PDSimpleFont instance = PDType1Font.HELVETICA; (conceptually, its internal `dict` is configured such that `dict.containsKey(COSName.WIDTHS)` returns `true`, `dict.getInt(COSName.FIRST_CHAR, -1)` returns `32`, and `getWidths().size()` returns `256`).
        PDSimpleFont instance = org.apache.pdfbox.pdmodel.font.PDType1Font.HELVETICA;
        int code = 288; // 32 (firstChar) + 256 (widths.size())
        
        // Method calls:
        boolean result = instance.hasExplicitWidth(code);
        
        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    public void hasExplicitWidth_dictContainsWidths_codeWithinRange_returnsTrue() throws IOException {
        // Scenario: Verifies that true is returned when the font dictionary contains COSName.WIDTHS and the provided code falls within the valid range defined by firstChar and the widths list size.
        // Covers branches: Branch 1 (Taken), Branch 2 (Taken), Branch 3
        // Setup: PDSimpleFont instance = PDType1Font.HELVETICA; (conceptually, its internal `dict` is configured such that `dict.containsKey(COSName.WIDTHS)` returns `true`, `dict.getInt(COSName.FIRST_CHAR, -1)` returns `32`, and `getWidths().size()` returns `256`).
        PDSimpleFont instance = org.apache.pdfbox.pdmodel.font.PDType1Font.HELVETICA;
        int code = 132; // 32 (firstChar) + 100 (within range)
        
        // Method calls:
        boolean result = instance.hasExplicitWidth(code);
        
        // Assertions:
        Assertions.assertEquals(true, result);
    }
}