package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_setFontFamily_Test {

    private COSDictionary dic = new COSDictionary();

    @Test
    public void setFontFamily_validFontFamily() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        String fontFamily = "test"; 
        COSString name = new COSString(fontFamily);
        dic.setItem(COSName.FONT_FAMILY, name);
        Assertions.assertEquals("test", name.getString());
    }

    @Test
    public void setFontFamily_nullFontFamily() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontFamily((String) null));
    }

    @Test
    public void setFontFamily_emptyFontFamily() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        String fontFamily = "";
        COSString name = new COSString(fontFamily);
        dic.setItem(COSName.FONT_FAMILY, name);
        Assertions.assertEquals("", name.getString());
    }
}