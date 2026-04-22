package org.apache.pdfbox.pdmodel.graphics;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDFontFactory;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontSetting_getFont_Test {

    @Test
    public void testGetFontReturnsPDFontWhenCOSDictionaryIsPresent() throws IOException {
        COSDictionary fontDictionary = new COSDictionary();
        PDFontSetting instance = new PDFontSetting();
        instance.setItem(COSName.FONT, (COSBase) fontDictionary);
        PDFont result = instance.getFont();
        Assertions.assertNotNull(result);
    }

    @Test
    public void testGetFontReturnsNullWhenNoCOSDictionaryIsPresent() throws IOException {
        PDFontSetting instance = new PDFontSetting();
        PDFont result = instance.getFont();
        Assertions.assertNull(result);
    }

    @Test
    public void testGetFontThrowsIOExceptionWhenFontCreationFails() throws IOException {
        COSDictionary fontDictionary = new COSDictionary();
        PDFontSetting instance = new PDFontSetting();
        instance.setItem(COSName.FONT, (COSBase) fontDictionary);
        Assertions.assertThrows(IOException.class, () -> instance.getFont());
    }
}