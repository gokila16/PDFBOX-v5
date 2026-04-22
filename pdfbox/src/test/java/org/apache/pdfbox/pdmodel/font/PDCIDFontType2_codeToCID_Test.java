package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType2;
import java.lang.NullPointerException;
import org.apache.pdfbox.cos.COSDictionary;

public class PDCIDFontType2_codeToCID_Test {

    @Test
    void codeToCIDThrowsNullPointerExceptionWhenParentIsNull() throws Exception {
        // Setup
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        int code = 0;

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.codeToCID(code));
    }
}