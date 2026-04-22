package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_setCharacterSet_Test {

    private class PDFontDescriptor {
        COSDictionary dic;

        public PDFontDescriptor(COSDictionary dic) {
            this.dic = dic != null ? dic : new COSDictionary();
        }

        public void setCharacterSet(String charSet) {
            COSString name = null;
            if (charSet != null) {
                name = new COSString(charSet);
            }
            dic.setItem(COSName.CHAR_SET, name);
        }
    }

    @Test
    public void setCharacterSet_validInput() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(null);
        instance.setCharacterSet("test");
        Assertions.assertEquals("test", ((COSString) instance.dic.getItem(COSName.CHAR_SET)).getString());
    }

    @Test
    public void setCharacterSet_nullInput() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setCharacterSet((String) null));
    }

    @Test
    public void setCharacterSet_emptyString() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor(null);
        instance.setCharacterSet("");
        Assertions.assertEquals("", ((COSString) instance.dic.getItem(COSName.CHAR_SET)).getString());
    }
}