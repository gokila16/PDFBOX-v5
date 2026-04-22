package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDPage_setCropBox_Test {

    @Test
    public void setCropBoxWithNull() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDPage page = new PDPage(cosDictionary);
        PDRectangle initialCropBox = new PDRectangle(0, 0, 100, 100);
        page.setCropBox(initialCropBox); // Set an initial value to ensure removal is tested

        // Method calls:
        page.setCropBox((PDRectangle) null);

        // Assertions:
        // The getCropBox() method in PDPage defaults to the MediaBox if the CropBox entry is not present.
        // Therefore, asserting that getCropBox() returns null is incorrect.
        // Instead, we should assert that the CROP_BOX entry has been removed from the underlying COSDictionary.
        COSDictionary pageDictionary = page.getCOSObject();
        Assertions.assertFalse(pageDictionary.containsKey(COSName.CROP_BOX), "CROP_BOX entry should be removed from the underlying dictionary after setting null");
    }

    @Test
    public void setCropBoxWithValidPDRectangle() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDPage page = new PDPage(cosDictionary);
        // PDRectangle(x, y, width, height)
        // Lower-left corner: (10, 20)
        // Upper-right corner: (x + width, y + height) = (10 + 100, 20 + 200) = (110, 220)
        PDRectangle expectedCropBox = new PDRectangle(10, 20, 100, 200);

        // Method calls:
        page.setCropBox(expectedCropBox);

        // Assertions:
        PDRectangle actualCropBox = page.getCropBox();
        Assertions.assertNotNull(actualCropBox, "CropBox should not be null");
        Assertions.assertTrue(actualCropBox.contains(10f, 20f), "CropBox should contain its lower-left corner");
        Assertions.assertTrue(actualCropBox.contains(55f, 110f), "CropBox should contain a point within its bounds");
        Assertions.assertFalse(actualCropBox.contains(5f, 15f), "CropBox should not contain a point outside its lower-left bounds");
        // The point (105f, 205f) is actually within the bounds of PDRectangle(10, 20, 100, 200)
        // (since 10 <= 105 <= 110 and 20 <= 205 <= 220).
        // To test a point outside its upper-right bounds, we need coordinates greater than (110, 220).
        Assertions.assertFalse(actualCropBox.contains(111f, 221f), "CropBox should not contain a point outside its upper-right bounds");
    }
}