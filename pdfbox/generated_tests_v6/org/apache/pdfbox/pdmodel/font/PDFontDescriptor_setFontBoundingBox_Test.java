package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_setFontBoundingBox_Test {

    @Test
    public void setFontBoundingBox_happyPath() throws Exception {
        COSDictionary dic = new COSDictionary(); // Initialize the COSDictionary
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        PDRectangle rect = new PDRectangle();
        instance.setFontBoundingBox(rect);
        Assertions.assertNotNull(instance);
        // Additional assertions can be added to verify the state of the instance after the method call.
    }

    @Test
    public void setFontBoundingBox_nullInput() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(new COSDictionary());
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontBoundingBox(null));
    }

    @Test
    public void setFontBoundingBox_edgeCase() throws Exception {
        COSDictionary dic = new COSDictionary(); // Initialize the COSDictionary
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        PDRectangle rect = new PDRectangle(); // Assuming this creates a rectangle with default values
        instance.setFontBoundingBox(rect);
        Assertions.assertNotNull(instance);
        // Additional assertions can be added to verify the state of the instance after the method call.
    }
}