package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDPage_getCropBox_Test {

    @Test
    void getCropBox_cropBoxDefinedAndWithinMediaBox() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSArray cropBoxArray = new COSArray();
        cropBoxArray.add(new COSFloat(50));
        cropBoxArray.add(new COSFloat(50));
        cropBoxArray.add(new COSFloat(500)); // urx
        cropBoxArray.add(new COSFloat(700)); // ury
        pageDictionary.setItem(COSName.CROP_BOX, cropBoxArray);
        COSArray mediaBoxArray = new COSArray();
        mediaBoxArray.add(new COSFloat(0));
        mediaBoxArray.add(new COSFloat(0));
        mediaBoxArray.add(new COSFloat(612)); // urx
        mediaBoxArray.add(new COSFloat(792)); // ury
        pageDictionary.setItem(COSName.MEDIA_BOX, mediaBoxArray);
        PDPage page = new PDPage(pageDictionary);
        
        // The expected PDRectangle should be constructed from a COSArray to match the internal creation
        // and avoid potential float precision issues when comparing PDRectangle objects.
        COSArray expectedCropBoxArray = new COSArray();
        expectedCropBoxArray.add(new COSFloat(50));
        expectedCropBoxArray.add(new COSFloat(50));
        expectedCropBoxArray.add(new COSFloat(500));
        expectedCropBoxArray.add(new COSFloat(700));
        PDRectangle expectedCropBox = new PDRectangle(expectedCropBoxArray);

        // Method calls:
        PDRectangle actualCropBox = page.getCropBox();

        // Assertions:
        assertNotNull(actualCropBox);
        // PDRectangle does not override equals() for value comparison, and direct getters are disallowed.
        // We compare the string representation of the rectangles, assuming PDRectangle.toString()
        // provides a meaningful representation of its coordinates.
        assertEquals(expectedCropBox.toString(), actualCropBox.toString());
    }

    @Test
    void getCropBox_cropBoxDefinedAndPartiallyOutsideMediaBox() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSArray cropBoxArray = new COSArray();
        cropBoxArray.add(new COSFloat(-10));
        cropBoxArray.add(new COSFloat(-10));
        cropBoxArray.add(new COSFloat(100)); // urx
        cropBoxArray.add(new COSFloat(100)); // ury
        pageDictionary.setItem(COSName.CROP_BOX, cropBoxArray);
        COSArray mediaBoxArray = new COSArray();
        mediaBoxArray.add(new COSFloat(0));
        mediaBoxArray.add(new COSFloat(0));
        mediaBoxArray.add(new COSFloat(612)); // urx
        mediaBoxArray.add(new COSFloat(792)); // ury
        pageDictionary.setItem(COSName.MEDIA_BOX, mediaBoxArray);
        PDPage page = new PDPage(pageDictionary);
        
        // The expected PDRectangle should be constructed from a COSArray to match the internal creation
        // and avoid potential float precision issues when comparing PDRectangle objects.
        // The crop box [-10, -10, 100, 100] clipped to media box [0, 0, 612, 792] results in [0, 0, 100, 100].
        COSArray expectedClippedBoxArray = new COSArray();
        expectedClippedBoxArray.add(new COSFloat(0));
        expectedClippedBoxArray.add(new COSFloat(0));
        expectedClippedBoxArray.add(new COSFloat(100));
        expectedClippedBoxArray.add(new COSFloat(100));
        PDRectangle expectedClippedBox = new PDRectangle(expectedClippedBoxArray);

        // Method calls:
        PDRectangle actualCropBox = page.getCropBox();

        // Assertions:
        assertNotNull(actualCropBox);
        // PDRectangle does not override equals() for value comparison, and direct getters are disallowed.
        // We compare the string representation of the rectangles, assuming PDRectangle.toString()
        // provides a meaningful representation of its coordinates.
        assertEquals(expectedClippedBox.toString(), actualCropBox.toString());
    }

    @Test
    void getCropBox_cropBoxNotDefined() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        // COSName.CROP_BOX is intentionally not set, so getInheritableAttribute returns null
        COSArray mediaBoxArray = new COSArray();
        mediaBoxArray.add(new COSFloat(0));
        mediaBoxArray.add(new COSFloat(0));
        mediaBoxArray.add(new COSFloat(612)); // urx
        mediaBoxArray.add(new COSFloat(792)); // ury
        pageDictionary.setItem(COSName.MEDIA_BOX, mediaBoxArray);
        PDPage page = new PDPage(pageDictionary);
        
        // The expected PDRectangle should be constructed from a COSArray to match the internal creation
        // and avoid potential float precision issues when comparing PDRectangle objects.
        COSArray expectedMediaBoxArray = new COSArray();
        expectedMediaBoxArray.add(new COSFloat(0));
        expectedMediaBoxArray.add(new COSFloat(0));
        expectedMediaBoxArray.add(new COSFloat(612));
        expectedMediaBoxArray.add(new COSFloat(792));
        PDRectangle expectedMediaBox = new PDRectangle(expectedMediaBoxArray);

        // Method calls:
        PDRectangle actualCropBox = page.getCropBox();

        // Assertions:
        assertNotNull(actualCropBox);
        // PDRectangle does not override equals() for value comparison, and direct getters are disallowed.
        // We compare the string representation of the rectangles, assuming PDRectangle.toString()
        // provides a meaningful representation of its coordinates.
        assertEquals(expectedMediaBox.toString(), actualCropBox.toString());
    }
}