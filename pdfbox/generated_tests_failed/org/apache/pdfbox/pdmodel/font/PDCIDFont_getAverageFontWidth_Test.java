package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;

import java.util.HashMap;
import java.util.Map;
import java.lang.Float;

public class PDCIDFont_getAverageFontWidth_Test {

    @Test
    void getAverageFontWidth_InitialCall_PositiveWidths_ReturnsCalculatedAverage() throws Exception {
        // Scenario: Verifies that on the first call with positive font widths, a correct positive average is calculated and returned.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true), Branch 4 (true), Branch 5 (true), Branch 6 (false)
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        COSArray wArray = new COSArray();
        wArray.add(COSNumber.get(String.valueOf(1)));
        wArray.add(COSNumber.get(String.valueOf(100.0f)));
        wArray.add(COSNumber.get(String.valueOf(2)));
        wArray.add(COSNumber.get(String.valueOf(200.0f)));
        fontDict.setItem(COSName.W, wArray);
        PDCIDFont font = new PDCIDFontType0(fontDict, null);

        // Method calls:
        float result = font.getAverageFontWidth();

        // Assertions:
        Assertions.assertEquals(150.0f, result, 0.001f);
    }

    @Test
    void getAverageFontWidth_InitialCall_WidthsIsNull_ReturnsDefaultWidth() throws Exception {
        // Scenario: Verifies that on the first call when the widths map is null, the default width is returned.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 5 (false), Branch 6 (true, `averageWidth <= 0`)
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        // No 'W' entry means widths will be null or empty
        PDCIDFont font = new PDCIDFontType0(fontDict, null);

        // Method calls:
        float result = font.getAverageFontWidth();

        // Assertions:
        // getDefaultWidth() is private, but its value is known to be 1000.0f in PDCIDFont
        Assertions.assertEquals(1000.0f, result, 0.001f);
    }

    @Test
    void getAverageFontWidth_InitialCall_WidthsIsEmpty_ReturnsDefaultWidth() throws Exception {
        // Scenario: Verifies that on the first call when the widths map is empty, the default width is returned.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (false), Branch 5 (false), Branch 6 (true, `averageWidth <= 0`)
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        COSArray wArray = new COSArray();
        fontDict.setItem(COSName.W, wArray); // Empty 'W' array
        PDCIDFont font = new PDCIDFontType0(fontDict, null);

        // Method calls:
        float result = font.getAverageFontWidth();

        // Assertions:
        // getDefaultWidth() is private, but its value is known to be 1000.0f in PDCIDFont
        Assertions.assertEquals(1000.0f, result, 0.001f);
    }

    @Test
    void getAverageFontWidth_InitialCall_OnlyNonPositiveWidths_ReturnsDefaultWidth() throws Exception {
        // Scenario: Verifies that on the first call when widths map contains only zero or negative widths, the default width is returned.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true), Branch 4 (false), Branch 5 (false), Branch 6 (true, `averageWidth <= 0`)
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        COSArray wArray = new COSArray();
        wArray.add(COSNumber.get(String.valueOf(1)));
        wArray.add(COSNumber.get(String.valueOf(0.0f)));
        wArray.add(COSNumber.get(String.valueOf(2)));
        wArray.add(COSNumber.get(String.valueOf(-50.0f)));
        fontDict.setItem(COSName.W, wArray);
        PDCIDFont font = new PDCIDFontType0(fontDict, null);

        // Method calls:
        float result = font.getAverageFontWidth();

        // Assertions:
        // getDefaultWidth() is private, but its value is known to be 1000.0f in PDCIDFont
        Assertions.assertEquals(1000.0f, result, 0.001f);
    }

    @Test
    void getAverageFontWidth_InitialCall_MixedWidths_PositiveAverage_ReturnsCalculatedAverage() throws Exception {
        // Scenario: Verifies that on the first call with mixed positive and non-positive widths, a correct positive average is calculated and returned.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true), Branch 4 (true, false), Branch 5 (true), Branch 6 (false)
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        COSArray wArray = new COSArray();
        wArray.add(COSNumber.get(String.valueOf(1)));
        wArray.add(COSNumber.get(String.valueOf(100.0f)));
        wArray.add(COSNumber.get(String.valueOf(2)));
        wArray.add(COSNumber.get(String.valueOf(0.0f)));
        wArray.add(COSNumber.get(String.valueOf(3)));
        wArray.add(COSNumber.get(String.valueOf(200.0f)));
        wArray.add(COSNumber.get(String.valueOf(4)));
        wArray.add(COSNumber.get(String.valueOf(-50.0f)));
        fontDict.setItem(COSName.W, wArray);
        PDCIDFont font = new PDCIDFontType0(fontDict, null);

        // Method calls:
        float result = font.getAverageFontWidth();

        // Assertions:
        Assertions.assertEquals(150.0f, result, 0.001f); // (100+200)/2
    }

    // This test case is omitted because it relies on manipulating 'averageWidth' to Float.NaN
    // after calculation, which is not possible via public API without violating constraints.
    // The scenario itself is also described as "not reachable by the current implementation logic".
    // @Test
    // void getAverageFontWidth_InitialCall_AverageBecomesNaN_ReturnsDefaultWidth() throws Exception { ... }

    @Test
    void getAverageFontWidth_SecondCall_ReturnsCachedAverage() throws Exception {
        // Scenario: Verifies that on subsequent calls, the cached `averageWidth` is returned without recalculation.
        // Covers branches: Branch 1 (false)
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        COSArray wArray = new COSArray();
        wArray.add(COSNumber.get(String.valueOf(1)));
        wArray.add(COSNumber.get(String.valueOf(100.0f)));
        wArray.add(COSNumber.get(String.valueOf(2)));
        wArray.add(COSNumber.get(String.valueOf(200.0f)));
        fontDict.setItem(COSName.W, wArray);
        PDCIDFont font = new PDCIDFontType0(fontDict, null);
        
        font.getAverageFontWidth(); // First call to calculate and cache averageWidth

        // Method calls:
        float result = font.getAverageFontWidth(); // Second call

        // Assertions:
        Assertions.assertEquals(150.0f, result, 0.001f);
    }

    // This test case is omitted because it relies on setting 'averageWidth' to Float.NaN initially,
    // which is not possible via public API without violating constraints.
    // @Test
    // void getAverageFontWidth_InitialAverageIsNaN_ReturnsNaN() throws Exception { ... }
}