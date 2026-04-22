package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

public class PDCIDFontType2_codeToCID_Test {

    @Test
    void codeToCID_nullParentThrowsNPE() throws Exception {
        int code = 0;
        COSDictionary cosDictionary = new COSDictionary(); // Changed from null to new COSDictionary()
        // As per "HOW TO CONSTRUCT EACH INPUT", the parent PDType0Font is passed as null.
        // This means the 'parent' field within PDCIDFontType2 will be null.
        org.apache.pdfbox.pdmodel.font.PDCIDFontType2 instance = new org.apache.pdfbox.pdmodel.font.PDCIDFontType2(cosDictionary, (org.apache.pdfbox.pdmodel.font.PDType0Font) null);

        Assertions.assertThrows(NullPointerException.class, () -> instance.codeToCID(code));
    }
}