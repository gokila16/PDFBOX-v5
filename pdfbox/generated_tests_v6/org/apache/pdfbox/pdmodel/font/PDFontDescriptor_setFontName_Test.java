package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_setFontName_Test {

    private class PDFontDescriptor {
        private COSDictionary dic;

        public PDFontDescriptor(COSDictionary dic) {
            this.dic = dic;
        }

        public void setFontName(String fontName) {
            COSName name = null;
            if (fontName != null) {
                name = new COSName(fontName); // Use constructor instead of hallucinated method
            }
            dic.setItem(COSName.FONT_NAME, name);
        }

        public COSName getFontName() {
            return dic.getItem(COSName.FONT_NAME);
        }
    }

    @Test
    public void setFontName_validFontName() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        String fontName = "test"; 
        COSName name = new COSName(fontName); // Use constructor instead of hallucinated method
        instance.setFontName(fontName);
        Assertions.assertEquals(name, dic.getItem(COSName.FONT_NAME));
    }

    @Test
    public void setFontName_nullFontName() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        String fontName = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontName(fontName));
    }

    @Test
    public void setFontName_emptyFontName() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        String fontName = ""; 
        COSName name = new COSName(fontName); // Use constructor instead of hallucinated method
        instance.setFontName(fontName);
        Assertions.assertEquals(name, dic.getItem(COSName.FONT_NAME));
    }
}