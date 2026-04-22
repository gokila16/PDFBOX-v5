package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class PDAnnotationLine_getStartPointEndingStyle_Test {

    @Test
    public void getStartPointEndingStyle_noLEEntry_returnsNone() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        // No `LE` entry is explicitly set, so it will be missing.

        // Method calls:
        String result = instance.getStartPointEndingStyle();

        // Assertions:
        assertEquals("None", result);
    }

    @Test
    public void getStartPointEndingStyle_LEEntryExists_arraySizeLessThanTwo_returnsNone() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray leArray = new COSArray();
        leArray.add(COSName.LE); // Add one element, size is 1, which is < 2
        dictionary.setItem(COSName.LE, leArray);

        // Method calls:
        String result = instance.getStartPointEndingStyle();

        // Assertions:
        assertEquals("None", result);
    }

    @Test
    public void getStartPointEndingStyle_LEEntryExists_arraySizeTwoOrMore_firstElementIsCOSName_returnsFirstElement() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray leArray = new COSArray();
        leArray.add(COSName.LE); // First element, its string value is "/LE"
        leArray.add(COSName.LE); // Second element, just to make size >= 2
        dictionary.setItem(COSName.LE, leArray);

        // Method calls:
        String result = instance.getStartPointEndingStyle();

        // Assertions:
        assertEquals("LE", result);
    }

    @Test
    public void getStartPointEndingStyle_LEEntryExists_arraySizeTwoOrMore_firstElementNotCOSName_returnsNone() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray leArray = new COSArray();
        COSFloat floatObject = new COSFloat(1.0f); // COSFloat is a COSBase but not a COSName
        leArray.add(floatObject); // First element, not a COSName
        leArray.add(COSName.LE); // Second element, just to make size >= 2
        dictionary.setItem(COSName.LE, leArray);

        // Method calls:
        String result = instance.getStartPointEndingStyle();

        // Assertions:
        assertEquals("None", result);
    }
}