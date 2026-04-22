package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.fontbox.encoding.Encoding;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;

public class Type1Encoding_fromFontBox_Test
{
    @Test
    public void fromFontBoxWithNullEncoding() throws Exception
    {
        // Setup: org.apache.fontbox.encoding.Encoding encoding = null;
        org.apache.fontbox.encoding.Encoding encoding = null;

        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> Type1Encoding.fromFontBox(encoding));
        Assertions.assertThrows(NullPointerException.class, () -> Type1Encoding.fromFontBox(encoding));
    }

    @Test
    public void fromFontBoxWithEmptyMapEncoding() throws Exception
    {
        // Setup:
        // Assumption: Encoding.getInstance(COSName.getPDFName("EmptyMapEncoding")) returns an Encoding object
        // whose getCodeToNameMap() method returns an empty map. This is necessary to cover Branch 2
        // given the constraints on parameter construction.
        org.apache.pdfbox.cos.COSName emptyMapName = org.apache.pdfbox.cos.COSName.getPDFName("EmptyMapEncoding");
        org.apache.fontbox.encoding.Encoding encoding = Encoding.getInstance(emptyMapName);

        // Method calls: Type1Encoding actualEncoding = Type1Encoding.fromFontBox(encoding);
        Type1Encoding actualEncoding = Type1Encoding.fromFontBox(encoding);

        // Assertions:
        // Assertions.assertNotNull(actualEncoding);
        // Assertions.assertTrue(actualEncoding.getCodeToNameMap().isEmpty());
        Assertions.assertNotNull(actualEncoding);
        Assertions.assertTrue(actualEncoding.getCodeToNameMap().isEmpty());
    }

    @Test
    public void fromFontBoxWithStandardEncoding() throws Exception
    {
        // Setup:
        // Assumption: Encoding.getInstance(COSName.getPDFName("StandardEncoding")) returns an Encoding object
        // whose getCodeToNameMap() method returns a non-empty map, typical for StandardEncoding.
        org.apache.pdfbox.cos.COSName standardName = org.apache.pdfbox.cos.COSName.getPDFName("StandardEncoding");
        org.apache.fontbox.encoding.Encoding encoding = Encoding.getInstance(standardName);

        // Method calls: Type1Encoding actualEncoding = Type1Encoding.fromFontBox(encoding);
        Type1Encoding actualEncoding = Type1Encoding.fromFontBox(encoding);

        // Assertions:
        // Assertions.assertNotNull(actualEncoding);
        // Assertions.assertFalse(actualEncoding.getCodeToNameMap().isEmpty());
        // Assert a known mapping from StandardEncoding, e.g., 'A' (code 65) maps to "A"
        // Assertions.assertEquals("A", actualEncoding.getName(65));
        Assertions.assertNotNull(actualEncoding);
        Assertions.assertFalse(actualEncoding.getCodeToNameMap().isEmpty());
        Assertions.assertEquals("A", actualEncoding.getName(65));
    }
}