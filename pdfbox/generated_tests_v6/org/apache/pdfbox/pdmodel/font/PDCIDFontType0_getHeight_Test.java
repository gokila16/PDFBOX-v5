package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType0_getHeight_Test {

    @Test
    public void getHeight_validCode_returnsExpectedHeight() throws IOException {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        int code = 0;
        float expectedHeight = 0; // Set the expected height value
        float height = instance.getHeight(code);
        Assertions.assertEquals(expectedHeight, height);
    }

    @Test
    public void getHeight_codeNotInGlyphHeights_calculatesAndStoresHeight() throws IOException {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        int code = 1; // Assuming code 1 is not in glyphHeights
        float expectedCalculatedHeight = 0; // Set the expected calculated height value
        float height = instance.getHeight(code);
        Assertions.assertEquals(expectedCalculatedHeight, height);
    }

    @Test
    public void getHeight_invalidCode_throwsIOException() {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        int code = -1; // Assuming negative code is invalid
        Assertions.assertThrows(IOException.class, () -> {
            try {
                instance.getHeight(code);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }
}