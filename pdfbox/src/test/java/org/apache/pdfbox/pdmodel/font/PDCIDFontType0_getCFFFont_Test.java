package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType0;
import org.apache.fontbox.cff.CFFFont;

public class PDCIDFontType0_getCFFFont_Test {

    @Test
    public void getCFFFontReturnsNullWhenNoCFFOrType1FontIsSet() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0(/* COSDictionary */null, /* PDType0Font */null);
        CFFFont result = instance.getCFFFont();
        assertEquals(null, result);
    }
}