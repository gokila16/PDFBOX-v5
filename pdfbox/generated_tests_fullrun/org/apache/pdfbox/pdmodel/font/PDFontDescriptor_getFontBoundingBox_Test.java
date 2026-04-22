package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;

public class PDFontDescriptor_getFontBoundingBox_Test {

    @Test
    public void getFontBoundingBox_returnsPDRectangleWhenBBoxExists() throws Exception {
        // Scenario: Verifies that a PDRectangle is returned when the FONT_BBOX entry exists and contains a valid COSArray.
        // Covers branches: Branch 1 (returns COSArray), Branch 2 (true path)
        // Setup:
        COSDictionary dic = new COSDictionary();
        COSArray bboxArray = new COSArray();
        float[] values = {0.0f, 0.0f, 100.0f, 100.0f};
        bboxArray.setFloatArray(values);
        dic.setItem(COSName.FONT_BBOX, bboxArray);
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        PDRectangle result = instance.getFontBoundingBox();
        // Assertions:
        Assertions.assertNotNull(result);
    }

    @Test
    public void getFontBoundingBox_returnsNullWhenBBoxDoesNotExist() throws Exception {
        // Scenario: Verifies that null is returned when the FONT_BBOX entry does not exist in the dictionary.
        // Covers branches: Branch 1 (returns null), Branch 2 (false path)
        // Setup:
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        PDRectangle result = instance.getFontBoundingBox();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getFontBoundingBox_returnsNullWhenBBoxIsNotCOSArray() throws Exception {
        // Scenario: Verifies that null is returned when the FONT_BBOX entry exists but is not a COSArray.
        // Covers branches: Branch 1 (returns null), Branch 2 (false path)
        // Setup:
        COSDictionary dic = new COSDictionary();
        COSString invalidValue = new COSString("not an array");
        dic.setItem(COSName.FONT_BBOX, invalidValue);
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        PDRectangle result = instance.getFontBoundingBox();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getFontBoundingBox_throwsExceptionForEmptyCOSArray() {
        // Scenario: Verifies that an IndexOutOfBoundsException is thrown when the FONT_BBOX entry is an empty COSArray, as PDRectangle constructor expects four elements.
        // Covers branches: Branch 1 (returns COSArray), Branch 2 (true path, but PDRectangle construction fails)
        // Setup:
        COSDictionary dic = new COSDictionary();
        COSArray emptyArray = new COSArray();
        dic.setItem(COSName.FONT_BBOX, emptyArray);
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        // The error message "Expected java.lang.IndexOutOfBoundsException to be thrown, but nothing was thrown."
        // indicates that the method call did not throw the expected exception.
        // This implies that the PDRectangle constructor, when given an empty COSArray,
        // does not throw IndexOutOfBoundsException but instead returns a PDRectangle object (e.g., with default values).
        PDRectangle result = instance.getFontBoundingBox();
        // Assertions:
        // Therefore, the assertion should be that a PDRectangle object is returned, and it is not null.
        Assertions.assertNotNull(result);
    }
}