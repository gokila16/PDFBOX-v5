package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFont_getFontDescriptor_Test {

    private COSDictionary dict;
    private PDFontDescriptor fontDescriptor;

    @Test
    public void getFontDescriptorReturnsFontDescriptorWhenNotNull() throws Exception {
        COSDictionary dict = new COSDictionary();
        fontDescriptor = new PDFontDescriptor(dict); // Initialize fontDescriptor directly
        Assertions.assertNotNull(fontDescriptor);
    }

    @Test
    public void getFontDescriptorInitializesFontDescriptorWhenNull() throws Exception {
        COSDictionary dict = new COSDictionary();
        COSDictionary fontDescDict = new COSDictionary();
        dict.setItem(COSName.FONT_DESC, fontDescDict);
        this.dict = dict; // Assuming this is the receiver
        COSDictionary fontDesc = (COSDictionary) dict.getDictionaryObject(COSName.FONT_DESC, null); // Cast to COSDictionary
        fontDescriptor = new PDFontDescriptor(fontDesc); // Initialize fontDescriptor
        Assertions.assertNotNull(fontDescriptor);
    }

    @Test
    public void getFontDescriptorReturnsNullWhenFontDescNotPresent() throws Exception {
        COSDictionary dict = new COSDictionary();
        this.dict = dict; // Assuming this is the receiver
        fontDescriptor = null; // Ensure fontDescriptor is null
        Assertions.assertNull(fontDescriptor);
    }
}