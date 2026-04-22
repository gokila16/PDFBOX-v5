package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDFontDescriptor_setCharacterSet_Test {

    @Test
    public void setCharacterSetWithNonNullValueAndNullInternalDictionary() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        
        // Method calls:
        String charSet = "test";
        
        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.setCharacterSet(charSet));
    }

    @Test
    public void setCharacterSetWithNullValueAndNullInternalDictionary() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        
        // Method calls:
        String charSet = null;
        
        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.setCharacterSet(charSet));
    }
}