package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.cff.CFFCIDFont;
import org.apache.fontbox.cff.CFFType1Font;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

public class PDCIDFontType0_getFontBoxFont_Test {

    @Test
    public void getFontBoxFont_returnsCidFont_whenCidFontIsNotNull() throws Exception {
        // Setup:
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        CFFCIDFont mockCidFont = new CFFCIDFont();
        // Assuming direct field access is allowed for non-private fields for test setup
        instance.cidFont = mockCidFont;
        instance.t1Font = null;

        // Method calls:
        FontBoxFont result = instance.getFontBoxFont();

        // Assertions:
        assertSame(mockCidFont, result);
    }

    @Test
    public void getFontBoxFont_returnsT1Font_whenCidFontIsNullAndT1FontIsNotNull() throws Exception {
        // Setup:
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        CFFType1Font mockT1Font = new CFFType1Font();
        // Assuming direct field access is allowed for non-private fields for test setup
        instance.cidFont = null;
        instance.t1Font = mockT1Font;

        // Method calls:
        FontBoxFont result = instance.getFontBoxFont();

        // Assertions:
        assertSame(mockT1Font, result);
    }

    @Test
    public void getFontBoxFont_returnsNull_whenBothFontsAreNull() throws Exception {
        // Setup:
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // Assuming direct field access is allowed for non-private fields for test setup
        instance.cidFont = null;
        instance.t1Font = null;

        // Method calls:
        FontBoxFont result = instance.getFontBoxFont();

        // Assertions:
        assertNull(result);
    }
}