package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDCIDFontType0_getWidthFromFont_Test {

    @Test
    void testGetWidthFromFont_NullDependenciesThrowsException() throws Exception {
        // Receiver (declaring class instance):
        // The previous error was a NullPointerException during the constructor call
        // because the COSDictionary was null.
        // Providing an empty COSDictionary allows the constructor to complete,
        // while still ensuring internal dependencies (like cidFont, t1Font, fontMatrixTransform)
        // remain null or uninitialized, leading to an NPE when getWidthFromFont is called.
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);

        // Parameter 1: int code
        int code = 0;

        // The getWidthFromFont method relies on internal fields (cidFont, t1Font, fontMatrixTransform)
        // which are initialized based on the COSDictionary and PDType0Font passed to the constructor.
        // Since null was passed for PDType0Font and an empty COSDictionary was passed,
        // these internal fields will likely be null, leading to a NullPointerException
        // when accessed within getWidthFromFont.
        assertThrows(NullPointerException.class, () -> {
            instance.getWidthFromFont(code);
        });
    }
}