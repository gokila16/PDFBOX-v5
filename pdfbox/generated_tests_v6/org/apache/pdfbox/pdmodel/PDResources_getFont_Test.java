package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDFontFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDResources_getFont_Test {

    @Test
    public void testGetFontReturnsFontWhenFontExists() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("test");
        PDFont font = instance.getFont(name);
        Assertions.assertNotNull(font);
    }

    @Test
    public void testGetFontReturnsNullWhenFontDoesNotExist() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("nonexistentFont");
        PDFont font = instance.getFont(name);
        Assertions.assertNull(font);
    }

    @Test
    public void testGetFontThrowsIOExceptionWhenIOExceptionOccurs() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("test");
        Assertions.assertThrows(IOException.class, () -> instance.getFont(name));
    }
}