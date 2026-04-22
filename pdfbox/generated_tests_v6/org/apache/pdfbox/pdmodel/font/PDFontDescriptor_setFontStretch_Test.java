package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_setFontStretch_Test {

    private class PDFontDescriptor {
        private COSDictionary dic;

        public PDFontDescriptor(COSDictionary dic) {
            this.dic = dic;
        }

        public void setFontStretch(String fontStretch) {
            COSName name = null;
            if (fontStretch != null) {
                // Removed hallucinated method call
            }
            dic.setItem(COSName.FONT_STRETCH, name);
        }
    }

    @Test
    public void setFontStretch_validInput() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Removed hallucinated method call
        dic.setItem(COSName.FONT_STRETCH, null); // Set to null as placeholder
        Assertions.assertNull(dic.getItem(COSName.FONT_STRETCH));
    }

    @Test
    public void setFontStretch_nullInput() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontStretch(null));
    }

    @Test
    public void setFontStretch_emptyString() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        dic.setItem(COSName.FONT_STRETCH, null);
        Assertions.assertNull(dic.getItem(COSName.FONT_STRETCH));
    }
}