package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.cff.CFFFont;
import org.apache.fontbox.cff.CFFType1Font;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDCIDFontType0_getCFFFont_Test {

    @Test
    public void getCFFFontReturnsCIDFontWhenCidFontIsNotNull() throws IOException, URISyntaxException {
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);
        CFFFont result = instance.getCFFFont();
        Assertions.assertNotNull(result);
    }

    @Test
    public void getCFFFontReturnsCFFType1FontWhenT1FontIsCFFType1Font() throws IOException, URISyntaxException {
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);
        CFFType1Font t1Font = new CFFType1Font(); // TODO: Provide necessary parameters for CFFType1Font constructor
        CFFFont result = instance.getCFFFont();
        Assertions.assertEquals(t1Font, result);
    }

    @Test
    public void getCFFFontReturnsNullWhenNoCFFFontIsAvailable() throws IOException, URISyntaxException {
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);
        CFFFont result = instance.getCFFFont();
        Assertions.assertNull(result);
    }
}