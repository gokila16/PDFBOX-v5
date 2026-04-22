package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.cff.CFFCIDFont;
import org.apache.fontbox.cff.CFFType1Font;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDCIDFontType0_getFontBoxFont_Test {

    @Test
    public void getFontBoxFontReturnsCidFontWhenCidFontIsNotNull() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        FontBoxFont cidFont = new CFFCIDFont(); // Assuming cidFont is instantiated here
        instance.getClass().getDeclaredField("cidFont").set(instance, cidFont); // Set cidFont to the instance
        FontBoxFont result = instance.getFontBoxFont();
        assertEquals(cidFont, result);
    }

    @Test
    public void getFontBoxFontReturnsT1FontWhenCidFontIsNull() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        FontBoxFont t1Font = new CFFType1Font(); // Assuming t1Font is instantiated here
        instance.getClass().getDeclaredField("t1Font").set(instance, t1Font); // Set t1Font to the instance
        FontBoxFont result = instance.getFontBoxFont();
        assertEquals(t1Font, result);
    }

    @Test
    public void getFontBoxFontThrowsNullPointerExceptionWhenBothFontsAreNull() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        FontBoxFont result = instance.getFontBoxFont();
        assertThrows(NullPointerException.class, () -> {
            result.toString(); // Call a method on result to trigger the exception
        });
    }
}