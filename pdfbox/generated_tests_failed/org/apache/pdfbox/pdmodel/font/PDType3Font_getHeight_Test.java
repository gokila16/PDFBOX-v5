package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDType3Font_getHeight_Test {

    /**
     * Helper method to create a PDType3Font instance with a configured font descriptor dictionary.
     * This allows setting up the internal state of the font descriptor for testing
     * without directly instantiating PDFontDescriptor in the test code.
     *
     * @param descDict The COSDictionary to use for the PDFontDescriptor. If null,
     *                 the font descriptor will not be set in the font's dictionary.
     * @return A PDType3Font instance configured with the provided descriptor dictionary.
     */
    private PDType3Font createFontWithDescriptor(COSDictionary descDict) throws IOException { // FIX: Declare IOException
        COSDictionary fontDict = new COSDictionary();
        if (descDict != null) {
            // Instead of creating a PDFontDescriptor object directly,
            // we place its COSDictionary into the font's dictionary.
            // PDType3Font.getFontDescriptor() will then create the PDFontDescriptor
            // internally from this dictionary.
            // FIX: COSName.FONT_DESCRIPTOR is not a public static field. Use COSName.getPDFName("FontDescriptor").
            fontDict.setItem(COSName.getPDFName("FontDescriptor"), descDict);
        }
        return new PDType3Font(fontDict);
    }

    @Test
    void getHeightReturnsZeroWhenFontDescriptorIsNull() throws IOException {
        // Scenario: Verifies that getHeight returns 0 when getFontDescriptor() returns null.
        // Covers branches: Branch 1 (false path)
        // Setup: PDType3Font instance = new PDType3Font(/* COSDictionary */null);
        // Assumption: With a null COSDictionary, getFontDescriptor() internally returns null.
        PDType3Font instance = new PDType3Font((COSDictionary) null);
        int code = 0;
        // Method calls: float result = instance.getHeight(code);
        float result = instance.getHeight(code);
        // Assertions: Assertions.assertEquals(0f, result);
        Assertions.assertEquals(0f, result);
    }

    @Test
    void getHeightReturnsHalfBboxHeightWhenBboxIsNotNullAndNonZero() throws IOException {
        // Scenario: Verifies that getHeight returns half of the bounding box height when a non-null PDRectangle with a non-zero height is available.
        // Covers branches: Branch 1 (true path), Branch 2 (true path), Branch 3 (false path)
        // Setup: PDRectangle and its backing COSDictionary are configured to represent a specific height.
        int code = 0;

        // FIX: The previous code attempted to create a PDRectangle from a COSDictionary,
        // which is not supported by PDRectangle constructors.
        // Instead, create PDRectangle directly using its float coordinates constructor.
        // This also removes the need for COSName.LOWER_LEFT_X, etc.
        PDRectangle mockBbox = new PDRectangle(0, 0, 100, 200); // This configuration results in an effective height of 200f

        COSDictionary descDict = new COSDictionary();
        // FIX: COSName.FONT_BBOX is not a public static field. Use COSName.getPDFName("FontBBox").
        descDict.setItem(COSName.getPDFName("FontBBox"), mockBbox); // Set the PDRectangle as the FONT_BBOX

        PDType3Font instance = createFontWithDescriptor(descDict);

        // Method calls: float result = instance.getHeight(code);
        float result = instance.getHeight(code);
        // Assertions: Assertions.assertEquals(100f, result); // Expected: 200f / 2
        Assertions.assertEquals(100f, result);
    }

    @Test
    void getHeightReturnsCapHeightWhenBboxIsNullAndCapHeightIsNonZero() throws IOException {
        // Scenario: Verifies that getHeight returns the cap height when the bounding box is null and cap height is non-zero.
        // Covers branches: Branch 1 (true path), Branch 2 (false path), Branch 3 (true path), Branch 4 (false path)
        // Setup: PDFontDescriptor's backing COSDictionary is configured with a specific CapHeight.
        int code = 0;

        COSDictionary descDict = new COSDictionary();
        // FONT_BBOX is not set, so getFontBoundingBox() will return null.
        // FIX: COSName.CAP_HEIGHT is not a public static field. Use COSName.getPDFName("CapHeight").
        descDict.setFloat(COSName.getPDFName("CapHeight"), 150f);

        PDType3Font instance = createFontWithDescriptor(descDict);

        // Method calls: float result = instance.getHeight(code);
        float result = instance.getHeight(code);
        // Assertions: Assertions.assertEquals(150f, result);
        Assertions.assertEquals(150f, result);
    }

    @Test
    void getHeightReturnsXHeightWhenBboxAndCapHeightAreZeroAndXHeightIsNonZeroPositive() throws IOException {
        // Scenario: Verifies that getHeight returns the x-height (potentially adjusted by descent) when bbox and cap height are zero, and x-height is non-zero positive.
        // Covers branches: Branch 1 (true path), Branch 2 (false path), Branch 3 (true path), Branch 4 (true path - condition only), Branch 5 (true path), Branch 6 (true path - condition only)
        // Setup: PDFontDescriptor's backing COSDictionary is configured with zero CapHeight and Ascent, and specific XHeight and Descent.
        int code = 0;

        COSDictionary descDict = new COSDictionary();
        // FONT_BBOX is not set, so getFontBoundingBox() will return null.
        // FIX: COSName.CAP_HEIGHT is not a public static field. Use COSName.getPDFName("CapHeight").
        descDict.setFloat(COSName.getPDFName("CapHeight"), 0f);
        // FIX: COSName.ASCENT is not a public static field. Use COSName.getPDFName("Ascent").
        descDict.setFloat(COSName.getPDFName("Ascent"), 0f); // Set to 0f to ensure we proceed to the XHeight block
        // FIX: COSName.XHEIGHT is not a public static field. Use COSName.getPDFName("XHeight").
        descDict.setFloat(COSName.getPDFName("XHeight"), 120f);
        // FIX: COSName.DESCENT is not a public static field. Use COSName.getPDFName("Descent").
        descDict.setFloat(COSName.getPDFName("Descent"), 30f); // This value will be subtracted as retval > 0

        PDType3Font instance = createFontWithDescriptor(descDict);

        // Method calls: float result = instance.getHeight(code);
        float result = instance.getHeight(code);
        // Assertions: Assertions.assertEquals(90f, result); // Expected: 120f - 30f
        Assertions.assertEquals(90f, result);
    }

    @Test
    void getHeightReturnsXHeightWhenBboxAndCapHeightAreZeroAndXHeightIsNonZeroNonPositive() throws IOException {
        // Scenario: Verifies that getHeight returns the x-height when bbox and cap height are zero, and x-height is non-zero non-positive.
        // Covers branches: Branch 1 (true path), Branch 2 (false path), Branch 3 (true path), Branch 4 (true path - condition only), Branch 5 (true path), Branch 6 (false path)
        // Setup: PDFontDescriptor's backing COSDictionary is configured with zero CapHeight and Ascent, and a non-positive XHeight.
        int code = 0;

        COSDictionary descDict = new COSDictionary();
        // FONT_BBOX is not set, so getFontBoundingBox() will return null.
        // FIX: COSName.CAP_HEIGHT is not a public static field. Use COSName.getPDFName("CapHeight").
        descDict.setFloat(COSName.getPDFName("CapHeight"), 0f);
        // FIX: COSName.ASCENT is not a public static field. Use COSName.getPDFName("Ascent").
        descDict.setFloat(COSName.getPDFName("Ascent"), 0f); // Set to 0f to ensure we proceed to the XHeight block
        // FIX: COSName.XHEIGHT is not a public static field. Use COSName.getPDFName("XHeight").
        descDict.setFloat(COSName.getPDFName("XHeight"), -50f);
        // DESCENT will not be subtracted because retval (-50f) is not > 0 (Branch 6 false path)

        PDType3Font instance = createFontWithDescriptor(descDict);

        // Method calls: float result = instance.getHeight(code);
        float result = instance.getHeight(code);
        // Assertions: Assertions.assertEquals(-50f, result);
        Assertions.assertEquals(-50f, result);
    }

    @Test
    void getHeightReturnsZeroWhenAllDescriptorValuesAreZero() throws IOException {
        // Scenario: Verifies that getHeight returns 0 when bounding box, cap height, ascent, and x-height are all zero.
        // Covers branches: Branch 1 (true path), Branch 2 (false path), Branch 3 (true path), Branch 4 (true path - condition only), Branch 5 (true path), Branch 6 (false path)
        // Setup: PDFontDescriptor's backing COSDictionary is configured with all relevant values set to zero.
        int code = 0;

        COSDictionary descDict = new COSDictionary();
        // FONT_BBOX is not set, so getFontBoundingBox() will return null.
        // FIX: COSName.CAP_HEIGHT is not a public static field. Use COSName.getPDFName("CapHeight").
        descDict.setFloat(COSName.getPDFName("CapHeight"), 0f);
        // FIX: COSName.ASCENT is not a public static field. Use COSName.getPDFName("Ascent").
        descDict.setFloat(COSName.getPDFName("Ascent"), 0f); // Set to 0f to ensure we proceed to the XHeight block
        // FIX: COSName.XHEIGHT is not a public static field. Use COSName.getPDFName("XHeight").
        descDict.setFloat(COSName.getPDFName("XHeight"), 0f);
        // DESCENT will not be subtracted because retval (0f) is not > 0 (Branch 6 false path)

        PDType3Font instance = createFontWithDescriptor(descDict);

        // Method calls: float result = instance.getHeight(code);
        float result = instance.getHeight(code);
        // Assertions: Assertions.assertEquals(0f, result);
        Assertions.assertEquals(0f, result);
    }
}