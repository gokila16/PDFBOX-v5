package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.util.BoundingBox;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDCIDFontType0_getBoundingBox_Test {

    @Test
    void getBoundingBoxReturnsGeneratedBoundingBox() throws Exception {
        COSDictionary cosDictionary = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType0 instance = new PDCIDFontType0(cosDictionary, (PDType0Font) null);
        BoundingBox boundingBox = instance.getBoundingBox();
        Assertions.assertNotNull(boundingBox);
    }

    @Test
    void getBoundingBoxReturnsCachedBoundingBox() throws Exception {
        COSDictionary cosDictionary = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType0 instance = new PDCIDFontType0(cosDictionary, (PDType0Font) null);
        BoundingBox boundingBox1 = instance.getBoundingBox(); // First call to generate
        BoundingBox boundingBox2 = instance.getBoundingBox(); // Second call to retrieve cached
        Assertions.assertSame(boundingBox1, boundingBox2);
    }

    @Test
    void getBoundingBoxThrowsNullPointerException() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getBoundingBox());
    }
}