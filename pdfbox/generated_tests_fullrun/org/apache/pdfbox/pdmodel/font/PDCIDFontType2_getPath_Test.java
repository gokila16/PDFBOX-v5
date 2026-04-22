package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType2;
import org.apache.pdfbox.cos.COSDictionary;

public class PDCIDFontType2_getPath_Test {

    @Test
    public void getPathThrowsNullPointerExceptionWhenFontsAreNull() throws Exception {
        // The original test failed because passing null for COSDictionary to the constructor
        // caused a NullPointerException during object construction, not during the getPath method call.
        // To allow the constructor to complete successfully and then test the behavior of getPath
        // when internal font objects are null, we provide an empty COSDictionary.
        // This ensures that internal font objects (like ttf or otf) within PDCIDFontType2
        // will likely be null, leading to an NPE when getPath attempts to use them.
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);

        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.getPath(0))
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPath(0));
    }
}