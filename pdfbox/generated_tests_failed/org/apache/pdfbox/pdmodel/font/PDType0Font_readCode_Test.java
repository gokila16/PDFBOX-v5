package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

public class PDType0Font_readCode_Test {

    @Test
    void readCodeThrowsIOExceptionWhenCMapIsNull() throws Exception {
        // The original constructor call 'new PDType0Font((COSDictionary) null)' caused a NullPointerException
        // because the PDType0Font constructor (via its superclass PDFont) attempts to access 'this.dict'
        // which would be null if a null COSDictionary is passed.
        // By providing an empty COSDictionary, we avoid the NullPointerException during construction.
        // An empty COSDictionary will result in the 'cMap' field being null within PDType0Font,
        // as the 'createCMap' method will not find a CMAP entry and return null.

        // The previous attempt failed with "Missing descendant font array" because PDType0Font's constructor
        // requires a /DescendantFonts entry in the dictionary.
        // To fix this, we create a COSDictionary and add an empty COSArray for /DescendantFonts.
        // We intentionally do NOT add a /CMap entry, so that the cMap field in PDType0Font remains null,
        // allowing the test to verify the intended IOException from readCode.
        COSDictionary fontDict = new COSDictionary();
        fontDict.setItem(COSName.DESCENDANT_FONTS, new COSArray());
        PDType0Font instance = new PDType0Font(fontDict);
        
        InputStream in = getClass().getClassLoader().getResourceAsStream("cweb.pdf");

        IOException thrownException = Assertions.assertThrows(IOException.class, () -> instance.readCode(in));
        Assertions.assertEquals("required cmap is null", thrownException.getMessage());
    }
}