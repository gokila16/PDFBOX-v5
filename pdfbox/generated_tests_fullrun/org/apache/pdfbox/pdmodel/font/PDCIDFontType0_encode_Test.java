package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.UnsupportedOperationException;
import org.apache.pdfbox.cos.COSDictionary;

public class PDCIDFontType0_encode_Test {

    @Test
    void encodeThrowsUnsupportedOperationException() throws Exception {
        // Setup
        COSDictionary fontDictionary = new COSDictionary();
        PDCIDFontType0 instance = new PDCIDFontType0(fontDictionary, (org.apache.pdfbox.pdmodel.font.PDType0Font) null);
        int unicode = 0;

        // Assertions
        Assertions.assertThrows(UnsupportedOperationException.class, () -> instance.encode(unicode));
    }
}